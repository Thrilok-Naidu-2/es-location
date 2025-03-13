package com.marksandspencer.dataextract.controller;

import jakarta.inject.Inject;

public class LocationExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_DATAEXTRACT_PATH = "/api/locations/v1/dataextract";

    @Inject
    private LocationExtractController locationExtractController;

    protected AbstractExtractController getController() {
        return locationExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_DATAEXTRACT_PATH;
    }

}
