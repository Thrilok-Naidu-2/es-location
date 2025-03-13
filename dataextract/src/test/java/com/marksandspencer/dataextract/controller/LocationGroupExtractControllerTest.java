package com.marksandspencer.dataextract.controller;

import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

//@MicronautTest
public class LocationGroupExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_GROUP_DATAEXTRACT_PATH = "/api/locations/v1/dataextract/groups";

    @Inject
    private LocationGroupExtractController locationGroupExtractController;

    @Inject
    @Client("/")
    HttpClient client;


    protected AbstractExtractController getController() {
        return locationGroupExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_GROUP_DATAEXTRACT_PATH;
    }

//    @Test
//    public void testLocationGroupExtractResponse() throws Exception {
//        shouldReturnResponseBasedOnStatus();
//    }
//
//    @Test
//    public void testLocationGroupExtractErrorResponse() throws Exception {
//        shouldReturnErrorMessageForException();
//    }
}
