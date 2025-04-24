package com.marksandspencer.es.webservice.handler;

import io.micronaut.context.annotation.Primary;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import io.micronaut.json.JsonSyntaxException;
import jakarta.inject.Singleton;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Primary
@Produces
@Singleton
public class CustomJsonErrorHandler implements ExceptionHandler<JsonSyntaxException, HttpResponse<?>> {

    @Override
    public HttpResponse<?> handle(HttpRequest request, JsonSyntaxException exception) {
        String errorReference = UUID.randomUUID().toString();

        String errorMessage = "JSON parse error: "
                + exception.getCause().getMessage()
                + " : Error Reference: " + errorReference;

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("message", errorMessage);

        return HttpResponse.status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }
}