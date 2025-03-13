package com.marksandspencer.dataextract.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.marksandspencer.dataextract.domain.response.DataExtractResponse;
import com.marksandspencer.dataextract.domain.response.ErrorResponse;
import com.marksandspencer.dataextract.domain.response.OngoingResponse;
import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.service.DataExtractService;
import com.marksandspencer.dataextract.service.DataExtractStatusHelper;
import com.marksandspencer.dataextract.service.DataExtractorAsync;
import com.marksandspencer.dataextract.service.impl.DataExtractServiceImpl;
import io.micronaut.context.annotation.Property;
import io.micronaut.context.annotation.Replaces;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.specification.RequestSpecification;
import jakarta.annotation.Resources;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.Instant;

import static com.marksandspencer.dataextract.domain.status.ExtractStatus.STARTED;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.startsWith;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@MicronautTest(transactional = false)
public abstract class AbstractExtractControllerTest {

    protected static final Instant CURRENT_TIME = Instant.parse("2017-06-19T10:20:30.456Z");

    protected static final Instant EXPECTED_AT = Instant.parse("2017-06-19T11:20:30.456Z");

    protected static final String SAS_TEST_URL = "https://sastesturl";

    protected static final HttpStatus ANY_STATUS_CODE = HttpStatus.ACCEPTED;

    protected static final int HTTP_CODE_INTERNAL_SERVER_ERROR = 500;

    protected static final String TEST_EXCEPTION_MESSAGE = "TestException";

    protected static final OngoingResponse DUMMY_RESPONSE = new OngoingResponse(STARTED, SAS_TEST_URL, CURRENT_TIME, EXPECTED_AT);

    protected static final ErrorResponse ERROR_RESPONSE = new ErrorResponse(TEST_EXCEPTION_MESSAGE);

    protected DataExtractService dataExtractService = mock(DataExtractService.class);

    protected ResponseBuilder responseBuilder = mock(ResponseBuilder.class);

    protected DataExtractStatus dataExtractStatus = mock(DataExtractStatus.class);

    /**
     * TODO: Previously in Spring Boot, this was done using MockMvcBuilders.
     * Try to find an actual way instead of this.
     */
    protected CommonTestController commonTestController = new CommonTestController(dataExtractService, responseBuilder);

    @Inject
    @Client("/")
    protected HttpClient client;

    protected abstract String getPath();

    @Test
    void shouldReturnResponseBasedOnStatus() throws Exception {
        when(dataExtractService.extractData()).thenReturn(dataExtractStatus);
        when(responseBuilder.createResponse(any())).thenReturn(DUMMY_RESPONSE);
        when(responseBuilder.selectStatusCode(dataExtractStatus)).thenReturn(ANY_STATUS_CODE);
        System.out.println();
//        HttpRequest<?> request = HttpRequest.GET(getPath()).accept(MediaType.APPLICATION_JSON);
//        HttpResponse<String> response = client.toBlocking().exchange(request, String.class);

        HttpResponse<DataExtractResponse> response = commonTestController.getDataExtract();
//        verify(dataExtractService).extractData();
//
        assertEquals(ANY_STATUS_CODE.getCode(), response.getStatus().getCode());
        assertEquals(DUMMY_RESPONSE, response.body());
    }

//    @Test
//    void shouldReturnResponseBasedOnStatus(RequestSpecification spec) throws Exception {
//        when(dataExtractService.extractData()).thenReturn(dataExtractStatus);
//        when(responseBuilder.createResponse(any())).thenReturn(DUMMY_RESPONSE);
//
//        spec
//                .accept(MediaType.APPLICATION_JSON)
//                .when()
//                .get(getPath())
//                .then()
//                .statusCode(HttpStatus.ACCEPTED.getCode()) // Adjust this if necessary
//                .body(equalTo(asJson(DUMMY_RESPONSE)));
//    }


    @Test
    public void shouldReturnErrorMessageForException() throws Exception {
        Throwable throwable = new NullPointerException(TEST_EXCEPTION_MESSAGE);
        when(dataExtractService.extractData()).thenThrow(throwable);
        when(responseBuilder.createErrorReponse(anyString())).thenReturn(ERROR_RESPONSE);

        // Perform the request
//        HttpResponse<?> response = client.toBlocking().exchange(
//                HttpRequest.GET(getPath()).accept(MediaType.APPLICATION_JSON),
//                String.class
//        );

        HttpResponse<DataExtractResponse> response = commonTestController.getDataExtract();

        // Assertions
        assertEquals(HTTP_CODE_INTERNAL_SERVER_ERROR, response.getStatus().getCode());
        assertEquals(ERROR_RESPONSE, response.getBody().get());

        // ArgumentCaptor to capture the argument passed to createErrorReponse
        ArgumentCaptor<String> argument = ArgumentCaptor.forClass(String.class);
        verify(responseBuilder).createErrorReponse(argument.capture());
        String message = argument.getValue();
        assertThat(message, startsWith(AbstractExtractController.ERROR_MESSAGE_HEAD));  // Replace with your actual constant or string

        // TODO: Validate
    }

    protected String asJson(DataExtractResponse response) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return objectMapper.writeValueAsString(response);
    }
}
