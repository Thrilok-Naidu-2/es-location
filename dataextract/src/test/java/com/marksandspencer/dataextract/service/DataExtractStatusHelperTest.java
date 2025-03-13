package com.marksandspencer.dataextract.service;

import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.helper.ExtractTimeUtils;
import com.marksandspencer.dataextract.repository.DataExtractStatusRepository;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.time.Instant;

import static com.marksandspencer.dataextract.domain.status.ExtractStatus.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

//@MicronautTest
public class DataExtractStatusHelperTest {

    private static final Instant EXTRACT_TIME = Instant.now();
    private static final String EXTRACT_NAME = "extractName1";

    //@Mock
    private DataExtractStatusRepository dataExtractStatusRepository = mock(DataExtractStatusRepository.class);

    //@Mock
    private ExtractTimeUtils extractTimeUtils = mock(ExtractTimeUtils.class);

    //@Mock
    private DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);

    private DataExtractStatusHelper dataExtractStatusHelper;

    @BeforeEach
    public void setup() {
        dataExtractStatusHelper = new DataExtractStatusHelper(dataExtractStatusRepository, extractTimeUtils, EXTRACT_NAME);
    }

    @Test
    public void shouldSetStatusAndTimeForExistingStatusWhenSettingStatus() {
        when(dataExtractStatusRepository.findByExtractName(EXTRACT_NAME)).thenReturn(dataExtractStatus); // subject to correction
        when(extractTimeUtils.getCurrentTime()).thenReturn(EXTRACT_TIME);

        dataExtractStatusHelper.setExtractionStatus(COMPLETED);

        verify(dataExtractStatus).setExtractStatus(COMPLETED);
        verify(dataExtractStatus).setExtractTime(EXTRACT_TIME);
        verify(dataExtractStatusRepository).save(dataExtractStatus);
    }

    @Test
    public void shouldCreateNewStatusIfDoesNotExistWhenSettingStatus() {
        when(dataExtractStatusRepository.findByExtractName(EXTRACT_NAME)).thenReturn(null);
        when(extractTimeUtils.getCurrentTime()).thenReturn(EXTRACT_TIME);

        DataExtractStatus dataExtractStatus = dataExtractStatusHelper.setExtractionStatus(IN_PROGRESS);

        assertEquals(IN_PROGRESS, dataExtractStatus.getExtractStatus());
        assertEquals(EXTRACT_NAME, dataExtractStatus.getExtractName());
        assertEquals(EXTRACT_TIME, dataExtractStatus.getExtractTime());
        verify(dataExtractStatusRepository).save(any(DataExtractStatus.class));
    }

    @Test
    public void shouldFlagAsRunningWhenExtractStarted() {
        assertTrue(dataExtractStatusHelper.isDataExtractionRunning(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, STARTED)));
    }

    @Test
    public void shouldFlagAsRunningWhenExtractInProgress() {
        assertTrue(dataExtractStatusHelper.isDataExtractionRunning(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, IN_PROGRESS)));
    }

    @Test
    public void shouldNotFlagAsRunningWhenExtractCompleted() {
        assertFalse(dataExtractStatusHelper.isDataExtractionRunning(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, COMPLETED)));
    }

    @Test
    public void shouldNotFlagAsRunningWhenExtractFailed() {
        assertFalse(dataExtractStatusHelper.isDataExtractionRunning(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, FAILED)));
    }

    @Test
    public void shouldNotFlagAsRunningBeforeFirstExtract() {
        assertFalse(dataExtractStatusHelper.isDataExtractionRunning(null));
    }

    @Test
    public void shouldNeedNewExtractAtFirstTime() {
        assertTrue(dataExtractStatusHelper.needNewExtract(null));
    }

    @Test
    public void shouldNeedNewExtractWhenLastGeneratedExtractFailed() {
        assertTrue(dataExtractStatusHelper.needNewExtract(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, FAILED)));
    }

    @Test
    public void shouldNeedNewExtractWhenLastGeneratedExtractHasExpired() {
        when(extractTimeUtils.hasExpired(EXTRACT_TIME)).thenReturn(true);
        assertTrue(dataExtractStatusHelper.needNewExtract(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, COMPLETED)));
    }

    @Test
    public void shouldNotNeedNewExtractWhenLastGeneratedExtractHasNotExpired() {
        when(extractTimeUtils.hasExpired(EXTRACT_TIME)).thenReturn(false);
        assertFalse(dataExtractStatusHelper.needNewExtract(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, COMPLETED)));
    }

    @Test
    public void shouldNotNeedNewExtractIfJustStarted() {
        assertFalse(dataExtractStatusHelper.needNewExtract(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, STARTED)));
    }

    @Test
    public void shouldNotNeedNewExtractIfInProgress() {
        assertFalse(dataExtractStatusHelper.needNewExtract(new DataExtractStatus(EXTRACT_NAME, EXTRACT_TIME, IN_PROGRESS)));
    }
}
