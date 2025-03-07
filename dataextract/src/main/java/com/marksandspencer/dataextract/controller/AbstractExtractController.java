package com.marksandspencer.dataextract.controller;

import com.marksandspencer.dataextract.domain.response.DataExtractResponse;
import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import com.marksandspencer.dataextract.exception.RequestHeaderMissingException;
import com.marksandspencer.dataextract.service.DataExtractService;
import io.micronaut.http.HttpHeaders;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import io.micronaut.http.annotation.Headers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/*import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;*/

import java.util.UUID;

public abstract class AbstractExtractController {

    public static final String ERROR_MESSAGE_HEAD = "Internal Server Error. Reference: ";

    public static final String APPLICATION_NAME_MISSING = "Sorry, your request is missing the 'Application-Name' header. {}";

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    protected final DataExtractService dataExtractService;

    protected final ResponseBuilder responseBuilder;

    //*****HttpHeaders headers = new HttpHeaders();

    protected AbstractExtractController(
            DataExtractService dataExtractService,
            ResponseBuilder responseBuilder) {
        this.dataExtractService = dataExtractService;
        this.responseBuilder = responseBuilder;
    }

//    protected HttpResponse<DataExtractResponse> getDataExtract() {
//
//        DataExtractStatus dataExtractStatus = dataExtractService.extractData(); //d-2
//
//        DataExtractResponse response = responseBuilder.createResponse(dataExtractStatus);
//        HttpStatus statusCode = responseBuilder.selectStatusCode(dataExtractStatus);
//
//        //***** return new ResponseEntity<>(response, statusCode);
//        return HttpResponse.status(statusCode).body(response);
//    }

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


    //*****@ExceptionHandler(Throwable.class)
    @Error()
    public HttpResponse<DataExtractResponse> genericExceptionHandler(Throwable throwable) {
        UUID uuid = UUID.randomUUID();
        //*****headers.setContentType(MediaType.APPLICATION_JSON);
        logger.error("Caught by generic exception handler. Reference: {}", uuid, throwable);

        DataExtractResponse dataExtractResponse = responseBuilder.createErrorReponse(ERROR_MESSAGE_HEAD + uuid);

        //***return new ResponseEntity<>(dataExtractResponse, headers, HttpStatus.INTERNAL_SERVER_ERROR);
        return HttpResponse.status(HttpStatus.INTERNAL_SERVER_ERROR).body(dataExtractResponse);
    }

    //**** @ExceptionHandler({ RequestHeaderMissingException.class})
    //***@ResponseStatus(value = HttpStatus.BAD_REQUEST)
    //*****  @ResponseBody
    @Error(exception = RequestHeaderMissingException.class)
    public HttpResponse<DataExtractResponse> handleApplicationHeaderMissing(RequestHeaderMissingException exception) {
        UUID uuid = UUID.randomUUID();
        //headers.setContentType(MediaType.APPLICATION_JSON);

        logger.info(APPLICATION_NAME_MISSING, uuid, exception);

        DataExtractResponse dataExtractResponse = responseBuilder.createErrorReponse(APPLICATION_NAME_MISSING);

        //***return new ResponseEntity<>(dataExtractResponse, headers, HttpStatus.BAD_REQUEST);
        return HttpResponse.status(HttpStatus.BAD_REQUEST).body(dataExtractResponse);
    }

}
