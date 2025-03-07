package com.marksandspencer.dataextract.controller;

import com.marksandspencer.dataextract.service.DataExtractService;

public class CommonTestController extends AbstractExtractController {
    protected CommonTestController(DataExtractService dataExtractService, ResponseBuilder responseBuilder) {
        super(dataExtractService, responseBuilder);
    }
}
