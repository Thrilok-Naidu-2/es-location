package com.marksandspencer.dataextract.controller;


import com.marksandspencer.dataextract.domain.response.ErrorResponse;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Error;
import io.micronaut.http.exceptions.HttpException;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/*import org.springframework.http.*;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;*/

import java.time.Instant;
import java.util.HashMap;
import java.util.UUID;

//***@ControllerAdvice
@Singleton
public class RestResponseEntityExceptionHandler {

    private final String stringLiteral = "  :  ";

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

   //** HttpHeaders headers = new HttpHeaders();


    @Error(global = true)
    protected HttpResponse<Object> handleHttpRequestMethodNotSupported(Exception ex) {
        String infoRef = logInfo(ex);
        //***headers.setContentType(MediaType.APPLICATION_JSON);
        //**return new ResponseEntity<>(new ErrorResponse(ex.getMessage() + stringLiteral + infoRef), headers, HttpStatus.METHOD_NOT_ALLOWED);
        return HttpResponse.status(HttpStatus.METHOD_NOT_ALLOWED).body(new ErrorResponse(ex.getMessage() + stringLiteral + infoRef));
    }

    @Error(exception = NoSuchMethodException.class)
    //***protected ResponseEntity<Object> handleNoHandlerFoundException(//**NoHandlerFoundException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
    protected HttpResponse<Object> handleNoHandlerFoundException(NoSuchMethodException ex) {
        HashMap<String, String> response = new HashMap<>();
        response.put("timestamp", String.valueOf(Instant.now().toEpochMilli()));
        response.put("status", "404");
        response.put("message", "");
        response.put("error", "Not Found");
       //** response.put("path", ex.getRequestURL());
        //**HttpHeaders httpHeaders = new HttpHeaders();
        //***httpHeaders.setContentType(MediaType.APPLICATION_JSON);
       //** return new ResponseEntity<>(response, httpHeaders, HttpStatus.NOT_FOUND);
        return HttpResponse.status(HttpStatus.NOT_FOUND).body(response);
    }

    private String logInfo(Exception ex) {
        String infoRef = "Error Reference: " + UUID.randomUUID();
        logger.info(infoRef, ex);
        return infoRef;
    }


}

