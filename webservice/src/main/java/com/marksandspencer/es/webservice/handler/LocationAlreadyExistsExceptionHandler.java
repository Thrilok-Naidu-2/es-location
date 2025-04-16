package com.marksandspencer.es.webservice.handler;

import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.exception.LocationAlreadyExistsException;
import io.micronaut.context.annotation.Requires;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@Singleton
@Requires(classes = { LocationAlreadyExistsException.class, ExceptionHandler.class })
public class LocationAlreadyExistsExceptionHandler implements ExceptionHandler<LocationAlreadyExistsException, HttpResponse<MessageResponse>> {

    private final Logger loggerObj = LoggerFactory.getLogger(this.getClass());

    @Override
    public HttpResponse<MessageResponse> handle(HttpRequest request, LocationAlreadyExistsException exception) {
        String errorRef = logInfo(exception);
        return HttpResponse.status(HttpStatus.BAD_REQUEST)
                .body(new MessageResponse(exception.getMessage() + "  :  " + errorRef));
    }

    private String logInfo(Exception ex) {
        String errorRef = "Error Reference: " + UUID.randomUUID();
        loggerObj.info(errorRef, ex.getMessage());
        return errorRef;
    }
}
