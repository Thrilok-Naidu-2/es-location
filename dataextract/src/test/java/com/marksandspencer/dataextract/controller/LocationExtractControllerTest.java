package com.marksandspencer.dataextract.controller;

import com.marksandspencer.dataextract.service.DataExtractService;
import com.marksandspencer.dataextract.service.impl.DataExtractServiceImpl;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;

public class LocationExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_DATAEXTRACT_PATH = "/api/locations/v1/dataextract";

    @Inject
    private LocationExtractController locationExtractController;

    @Inject
    @Client("/")
    HttpClient client;

    protected AbstractExtractController getController() {
        return locationExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_DATAEXTRACT_PATH;
    }

    @Test
    public void testLocationExtractResponse() throws Exception {
        shouldReturnResponseBasedOnStatus();
    }

    @Test
    public void testLocationExtractErrorResponse() throws Exception {
        shouldReturnErrorMessageForException();
    }
}
