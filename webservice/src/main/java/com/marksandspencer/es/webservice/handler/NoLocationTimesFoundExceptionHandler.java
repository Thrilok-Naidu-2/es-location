package com.marksandspencer.es.webservice.handler;

import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.exception.NoLocationFoundException;
import com.marksandspencer.es.webservice.exception.NoLocationTimesFoundException;
import io.micronaut.context.annotation.Requires;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@Produces
@Singleton
@Requires(classes = { NoLocationTimesFoundException.class, ExceptionHandler.class })
public class NoLocationTimesFoundExceptionHandler implements ExceptionHandler<NoLocationTimesFoundException, HttpResponse<MessageResponse>> {

    private final Logger loggerObj = LoggerFactory.getLogger(this.getClass());

    @Override
    public HttpResponse<MessageResponse> handle(HttpRequest request, NoLocationTimesFoundException exception) {
        return HttpResponse.notFound(new MessageResponse(exception.getMessage() + "  :  " + logInfo(exception)))
                .status(HttpStatus.NOT_FOUND);
    }

    private String logInfo(Exception ex) {
        String infoRef = "Info Reference: " + UUID.randomUUID();
        // purposefully skipping this endpoint exception as its from prometheus which we don't use anymore
        if (!ex.getMessage().contains("No endpoint GET /metrics")) {
            loggerObj.info(infoRef, ex.getMessage());
        }
        return infoRef;
    }
}
