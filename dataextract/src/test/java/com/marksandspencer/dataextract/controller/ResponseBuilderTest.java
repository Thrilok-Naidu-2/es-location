package com.marksandspencer.dataextract.controller;

import com.marksandspencer.blob.service.BlobManager;
import com.marksandspencer.dataextract.domain.response.CompletedResponse;
import com.marksandspencer.dataextract.domain.response.DataExtractResponse;
import com.marksandspencer.dataextract.domain.response.ErrorResponse;
import com.marksandspencer.dataextract.domain.response.OngoingResponse;
import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.domain.status.ExtractStatus;
import com.marksandspencer.dataextract.helper.ExtractTimeUtils;
import io.micronaut.http.HttpStatus;
import org.apache.commons.lang3.NotImplementedException;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static com.marksandspencer.dataextract.domain.status.ExtractStatus.COMPLETED;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.FAILED;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.IN_PROGRESS;
import static com.marksandspencer.dataextract.domain.status.ExtractStatus.STARTED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ResponseBuilderTest {

    private static final String EXTRACT_NAME = "anyExtractName";

    private static final Instant CURRENT_TIME = Instant.parse("2017-06-19T10:20:30.456Z");

    private static final Instant EXPECTED_AT = Instant.parse("2017-06-19T11:20:30.456Z");

    private static final Instant CREATED_AT = Instant.parse("2017-06-19T12:20:30.456Z");

    private static final Instant EXPIRES_AT = Instant.parse("2017-06-19T13:20:30.456Z");

    private static final String SAS_TEST_URL = "https://sastesturl";

    private static final String TEST_EXCEPTION_MESSAGE = "TestException";

    private static final int HTTP_CODE_CREATED = 201;

    private static final int HTTP_CODE_ACCEPTED = 202;

    private static final String ERROR_MESSAGE = "error message";

    ExtractTimeUtils extractTimeUtils = mock(ExtractTimeUtils.class);

    BlobManager blobManager = mock(BlobManager.class);

    ResponseBuilder responseBuilder = new ResponseBuilder(extractTimeUtils, blobManager);

    @Test
    void createStartedResponse() {
        testOngoingResponseCreation(STARTED);
    }

    @Test
    void createInProgressResponse() {
        testOngoingResponseCreation(IN_PROGRESS);
    }

    private void testOngoingResponseCreation(ExtractStatus extractStatus) {
        DataExtractStatus dataExtractStatus = new DataExtractStatus(EXTRACT_NAME, CURRENT_TIME, extractStatus);
        when(extractTimeUtils.getExpectedTime(CURRENT_TIME)).thenReturn(EXPECTED_AT);
        when(blobManager.getSharedAccessSignatureUriWithPolicy()).thenReturn(SAS_TEST_URL);
        DataExtractResponse result = responseBuilder.createResponse(dataExtractStatus);
        OngoingResponse expectedResponse = new OngoingResponse(extractStatus, SAS_TEST_URL, CURRENT_TIME, EXPECTED_AT);
        assertEquals(expectedResponse, result);
    }

    @Test
    void createCompletedResponse() {
        DataExtractStatus dataExtractStatus = new DataExtractStatus(EXTRACT_NAME, CREATED_AT, COMPLETED);
        when(extractTimeUtils.getExpiryTime(CREATED_AT)).thenReturn(EXPIRES_AT);
        when(blobManager.getSharedAccessSignatureUriWithPolicy()).thenReturn(SAS_TEST_URL);
        DataExtractResponse result = responseBuilder.createResponse(dataExtractStatus);
        CompletedResponse expectedResponse = new CompletedResponse(COMPLETED, SAS_TEST_URL, CREATED_AT, EXPIRES_AT);
        assertEquals(expectedResponse, result);
    }

    @Test
    void createResponseNotImplementedForFailedStatus() {
        DataExtractStatus dataExtractStatus = new DataExtractStatus(EXTRACT_NAME, CURRENT_TIME, FAILED);
        assertThrows(NotImplementedException.class, () -> responseBuilder.createResponse(dataExtractStatus));
    }

    @Test
    void createErrorResponseWithMessage() {
        ErrorResponse response = responseBuilder.createErrorReponse(ERROR_MESSAGE);
        ErrorResponse expectedResponse = new ErrorResponse(ERROR_MESSAGE);
        assertEquals(expectedResponse, response);
    }

    @Test
    void createErrorResponseFromException() {
        Throwable throwable = new IllegalArgumentException(TEST_EXCEPTION_MESSAGE);
        ErrorResponse response = responseBuilder.createErrorReponse(throwable);
        ErrorResponse expectedResponse = new ErrorResponse(TEST_EXCEPTION_MESSAGE);
        assertEquals(expectedResponse, response);
    }

    @Test
    void selectStatusCodeForStarted() {
        DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);
        when(dataExtractStatus.getExtractStatus()).thenReturn(STARTED);
        HttpStatus statusCode = responseBuilder.selectStatusCode(dataExtractStatus);
        assertEquals(HTTP_CODE_ACCEPTED, statusCode.getCode());
    }

    @Test
    void selectStatusCodeForInProgress() {
        DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);
        when(dataExtractStatus.getExtractStatus()).thenReturn(IN_PROGRESS);
        HttpStatus statusCode = responseBuilder.selectStatusCode(dataExtractStatus);
        assertEquals(HTTP_CODE_ACCEPTED, statusCode.getCode());
    }

    @Test
    void selectStatusCodeForCompleted() {
        DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);
        when(dataExtractStatus.getExtractStatus()).thenReturn(COMPLETED);
        HttpStatus statusCode = responseBuilder.selectStatusCode(dataExtractStatus);
        assertEquals(HTTP_CODE_CREATED, statusCode.getCode());
    }

    @Test
    void selectStatusCodeNotImplementedForFailedStatus() {
        DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);
        when(dataExtractStatus.getExtractStatus()).thenReturn(FAILED);
        assertThrows(NotImplementedException.class, () -> responseBuilder.selectStatusCode(dataExtractStatus));
    }
}
