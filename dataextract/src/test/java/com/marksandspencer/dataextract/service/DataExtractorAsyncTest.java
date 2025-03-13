package com.marksandspencer.dataextract.service;

import com.marksandspencer.blob.exception.ExtractUploadConfirmationException;
import com.marksandspencer.blob.service.BlobManager;
import com.marksandspencer.dataextract.exception.NoExtractCreatedException;
import com.marksandspencer.dataextract.helper.ExtractUtility;
import com.marksandspencer.dataextract.testdata.MongoTestRepository;
import com.marksandspencer.dataextract.testdata.TestData;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static com.marksandspencer.dataextract.domain.status.ExtractStatus.COMPLETED;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.FAILED;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

//@MicronautTest
public class DataExtractorAsyncTest {

    private static final String JSON_FILE_PATH = "jsonFilePath";
    private static final int WAITING_TIME_MS = 300000; // 5 MIN
    private static final int SLEEPING_TIME_MS = 5000; // 5 Seconds

    //@Mock
    private MongoTestRepository repository = mock(MongoTestRepository.class);

    //@Mock
    private BlobManager blobManager = mock(BlobManager.class);

    //@Mock
    private ExtractUtility extractUtility = mock(ExtractUtility.class);

    //@Mock
    private DataExtractStatusHelper statusHelper = mock(DataExtractStatusHelper.class);

    //@Inject
    private DataExtractorAsync asyncExtractor = new DataExtractorAsync(repository, blobManager, extractUtility, statusHelper);

    //@Mock
    private List<TestData> testDataList = Collections.singletonList(mock(TestData.class));


    @BeforeEach
    void setup() {
        Mockito.reset(repository, blobManager, extractUtility, statusHelper);
    }

    @Test
    public void startDataExtract() throws IOException, InterruptedException {
        when(repository.findAll()).thenReturn(testDataList);
        when(extractUtility.createJsonFile(testDataList)).thenReturn(JSON_FILE_PATH);

        asyncExtractor.startFullDataExtractAsync();

        InOrder inOrder = inOrder(blobManager, statusHelper);
        inOrder.verify(blobManager, times(1)).uploadFileAndWaitForCompletion(JSON_FILE_PATH, WAITING_TIME_MS, SLEEPING_TIME_MS);
        inOrder.verify(statusHelper, times(1)).setExtractionStatus(COMPLETED);
    }

    @Test
    public void shouldSetStatusFailedIfThereIsExceptionWhenExtractingData() throws IOException, InterruptedException {
        when(repository.findAll()).thenThrow(new IllegalArgumentException("Test exception"));

        Executable fullExtractorTestExecutable = () -> asyncExtractor.startFullDataExtractAsync();
        assertThrows(NoExtractCreatedException.class, fullExtractorTestExecutable);

        verify(blobManager, never()).uploadFileAndWaitForCompletion(anyString(), anyInt(), anyInt());
        verify(statusHelper, times(1)).setExtractionStatus(FAILED);
    }

    @Test
    @DisplayName("Fail extraction if Blob Manager throws ExtractUploadConfirmationException")
    public void shouldSetStatusFailedIfThereIsExceptionFromBlobManager() throws IOException, InterruptedException {
        doThrow(new ExtractUploadConfirmationException("a message"))
                .when(blobManager).uploadFileAndWaitForCompletion(null, WAITING_TIME_MS, SLEEPING_TIME_MS);

        Executable fullExtractorTestExecutable = () -> asyncExtractor.startFullDataExtractAsync();
        assertThrows(NoExtractCreatedException.class, fullExtractorTestExecutable, "a message");

        verify(blobManager, never()).uploadFileAndWaitForCompletion(anyString(), anyInt(), anyInt());
        verify(statusHelper, times(1)).setExtractionStatus(FAILED);
    }
}
