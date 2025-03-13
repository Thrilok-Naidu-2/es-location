package com.marksandspencer.dataextract.controller;

import jakarta.inject.Inject;

public class LocationTimesExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_TIMES_DATAEXTRACT_PATH = "/api/locations/v1/dataextract/times";

    @Inject
    private LocationTimesExtractController locationTimesExtractController;

    protected AbstractExtractController getController() {
        return locationTimesExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_TIMES_DATAEXTRACT_PATH;
    }

}
