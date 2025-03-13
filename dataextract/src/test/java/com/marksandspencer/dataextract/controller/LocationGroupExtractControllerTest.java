package com.marksandspencer.dataextract.controller;

import jakarta.inject.Inject;

public class LocationGroupExtractControllerTest extends AbstractExtractControllerTest {

    private static final String LOCATION_GROUP_DATAEXTRACT_PATH = "/api/locations/v1/dataextract/groups";

    @Inject
    private LocationGroupExtractController locationGroupExtractController;

    protected AbstractExtractController getController() {
        return locationGroupExtractController;
    }

    @Override
    protected String getPath() {
        return LOCATION_GROUP_DATAEXTRACT_PATH;
    }

}
