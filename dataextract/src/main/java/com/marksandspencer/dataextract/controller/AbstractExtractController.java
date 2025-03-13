package com.marksandspencer.dataextract.controller;

import com.marksandspencer.dataextract.domain.response.DataExtractResponse;
import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.exception.RequestHeaderMissingException;
import com.marksandspencer.dataextract.service.DataExtractService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public abstract class AbstractExtractController {

    public static final String ERROR_MESSAGE_HEAD = "Internal Server Error. Reference: ";

    public static final String APPLICATION_NAME_MISSING = "Sorry, your request is missing the 'Application-Name' header. {}";

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    protected final DataExtractService dataExtractService;

    protected final ResponseBuilder responseBuilder;

    protected AbstractExtractController(
            DataExtractService dataExtractService,
            ResponseBuilder responseBuilder) {
        this.dataExtractService = dataExtractService;
        this.responseBuilder = responseBuilder;
    }

    protected HttpResponse<DataExtractResponse> getDataExtract() {
        try {
            DataExtractStatus dataExtractStatus = dataExtractService.extractData(); // d-2

            DataExtractResponse response = responseBuilder.createResponse(dataExtractStatus);
            HttpStatus statusCode = responseBuilder.selectStatusCode(dataExtractStatus);

            return HttpResponse.status(statusCode).body(response);
        } catch (Exception e) {
            logger.error("Error occurred during data extraction", e);
            return genericExceptionHandler(e);
        }
    }

    @Error()
    public HttpResponse<DataExtractResponse> genericExceptionHandler(Throwable throwable) {
        UUID uuid = UUID.randomUUID();
        logger.error("Caught by generic exception handler. Reference: {}", uuid, throwable);
        DataExtractResponse dataExtractResponse = responseBuilder.createErrorReponse(ERROR_MESSAGE_HEAD + uuid);
        return HttpResponse.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dataExtractResponse);
    }

    @Error(exception = RequestHeaderMissingException.class)
    public HttpResponse<DataExtractResponse> handleApplicationHeaderMissing(RequestHeaderMissingException exception) {
        UUID uuid = UUID.randomUUID();
        logger.info(APPLICATION_NAME_MISSING, uuid, exception);
        DataExtractResponse dataExtractResponse = responseBuilder.createErrorReponse(APPLICATION_NAME_MISSING);
        return HttpResponse.status(HttpStatus.BAD_REQUEST).body(dataExtractResponse);
    }

}
