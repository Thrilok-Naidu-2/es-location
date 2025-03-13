package com.marksandspencer.dataextract.service;

import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.service.impl.DataExtractServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;

import java.io.IOException;
import java.time.Instant;

import static com.marksandspencer.dataextract.domain.status.ExtractStatus.COMPLETED;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.IN_PROGRESS;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.STARTED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class DataExtractServiceTest {

    private DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);

    private DataExtractStatus newDataExtractStatus = mock(DataExtractStatus.class);

    private DataExtractStatusHelper statusHelper = mock(DataExtractStatusHelper.class);

    private DataExtractorAsync asyncExtractor = mock(DataExtractorAsync.class);

    private DataExtractServiceImpl dataExtractService = new DataExtractServiceImpl(statusHelper, asyncExtractor);

    @BeforeEach
    void setup() {
        Mockito.reset(statusHelper, asyncExtractor);
    }

    @Test
    public void shouldStartNewExtractIfNeedNewExtract() {
        when(statusHelper.getDataExtractStatus()).thenReturn(dataExtractStatus);
        when(statusHelper.needNewExtract(dataExtractStatus)).thenReturn(true);
        when(statusHelper.setExtractionStatus(STARTED)).thenReturn(newDataExtractStatus);

        DataExtractStatus returnedStatus = dataExtractService.extractData();

        InOrder inOrder = inOrder(statusHelper, asyncExtractor);
        inOrder.verify(statusHelper).setExtractionStatus(STARTED);
        inOrder.verify(asyncExtractor).startFullDataExtractAsync();

        assertEquals(newDataExtractStatus, returnedStatus);
    }

    @Test
    public void shouldNotStartNewExtractIfDoesNotNeedNewExtract() throws IOException {
        final DataExtractStatus status = new DataExtractStatus("extractName", Instant.now(), COMPLETED);
        final DataExtractStatus expectedStatus = cloneStatus(status);

        when(statusHelper.getDataExtractStatus()).thenReturn(status);
        when(statusHelper.needNewExtract(status)).thenReturn(false);
        when(statusHelper.isDataExtractionRunning(status)).thenReturn(false);

        DataExtractStatus returnedStatus = dataExtractService.extractData();

        assertEquals(expectedStatus, returnedStatus);

        verify(statusHelper, never()).setExtractionStatus(STARTED);
        verify(asyncExtractor, never()).startFullDataExtractAsync();
    }

    @Test
    public void shouldSetStatusToInProgressIfExtractAlreadyRunning() throws IOException {
        final DataExtractStatus status = new DataExtractStatus("extractName", Instant.now(), STARTED);
        final DataExtractStatus expectedStatus = cloneStatus(status);
        expectedStatus.setExtractStatus(IN_PROGRESS);

        when(statusHelper.getDataExtractStatus()).thenReturn(status);
        when(statusHelper.needNewExtract(status)).thenReturn(false);
        when(statusHelper.isDataExtractionRunning(status)).thenReturn(true);

        DataExtractStatus returnedStatus = dataExtractService.extractData();

        assertEquals(expectedStatus, returnedStatus);

        verify(statusHelper, never()).setExtractionStatus(STARTED);
        verify(asyncExtractor, never()).startFullDataExtractAsync();
    }

    private DataExtractStatus cloneStatus(DataExtractStatus status) {
        return new DataExtractStatus(status.getExtractName(), status.getExtractTime(), status.getExtractStatus());
    }
}
