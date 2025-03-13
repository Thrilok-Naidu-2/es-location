package com.marksandspencer.dataextract.controller;


import com.marksandspencer.dataextract.domain.response.ErrorResponse;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.HashMap;
import java.util.UUID;

@Singleton
public class RestResponseEntityExceptionHandler {

    private final String stringLiteral = "  :  ";

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Error(global = true)
    protected HttpResponse<Object> handleHttpRequestMethodNotSupported(Exception ex) {
        String infoRef = logInfo(ex);
        return HttpResponse.status(HttpStatus.METHOD_NOT_ALLOWED).body(new ErrorResponse(ex.getMessage() + stringLiteral + infoRef));
    }

    @Error(exception = NoSuchMethodException.class)
    protected HttpResponse<Object> handleNoHandlerFoundException(NoSuchMethodException ex) {
        HashMap<String, String> response = new HashMap<>();
        response.put("timestamp", String.valueOf(Instant.now().toEpochMilli()));
        response.put("status", "404");
        response.put("message", "");
        response.put("error", "Not Found");
        return HttpResponse.status(HttpStatus.NOT_FOUND).body(response);
    }

    private String logInfo(Exception ex) {
        String infoRef = "Error Reference: " + UUID.randomUUID();
        logger.info(infoRef, ex);
        return infoRef;
    }


}

