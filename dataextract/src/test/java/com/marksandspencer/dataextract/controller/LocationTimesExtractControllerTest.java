package com.marksandspencer.dataextract.controller;

import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

//@MicronautTest
public class LocationTimesExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_TIMES_DATAEXTRACT_PATH = "/api/locations/v1/dataextract/times";

    @Inject
    private LocationTimesExtractController locationTimesExtractController;

    @Inject
    @Client("/")
    HttpClient client;


    protected AbstractExtractController getController() {
        return locationTimesExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_TIMES_DATAEXTRACT_PATH;
    }

//    @Test
//    public void testLocationTimesExtractResponse() throws Exception {
//        shouldReturnResponseBasedOnStatus();
//    }
//
//    @Test
//    public void testLocationTimesExtractErrorResponse() throws Exception {
//        shouldReturnErrorMessageForException();
//    }
}
