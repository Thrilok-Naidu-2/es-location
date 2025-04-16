package com.marksandspencer.es.webservice.handler;

import com.marksandspencer.es.webservice.exception.RequestHeaderMissingException;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Singleton
public class GlobalExceptionHandler {

    private final Logger loggerObj = LoggerFactory.getLogger(this.getClass());

    @Error(exception = RequestHeaderMissingException.class)
    public HttpResponse<Map<String, Object>> handleRequestHeaderMissingException(RequestHeaderMissingException exception) {
        String errorRef = logInfo(exception);

        Map<String, Object> errorMap = new HashMap<>();
        errorMap.put("status", "error");
        errorMap.put("message", "Sorry, your request is missing the 'Application-Name' header.");
        errorMap.put("errorReference", errorRef);

        return HttpResponse.status(HttpStatus.BAD_REQUEST)
                .body(errorMap);
    }

    private String logInfo(Exception ex) {
        String errorRef = "Error Reference: " + UUID.randomUUID();
        loggerObj.info(errorRef, ex.getMessage());
        return errorRef;
    }
}
