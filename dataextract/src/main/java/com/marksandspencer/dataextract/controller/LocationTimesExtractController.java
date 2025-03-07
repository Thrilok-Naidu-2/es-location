package com.marksandspencer.dataextract.controller;

import com.marksandspencer.dataextract.domain.response.DataExtractResponse;
import com.marksandspencer.dataextract.logging.AspectjLogger;
import com.marksandspencer.dataextract.service.DataExtractService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Controller(value = "/api/locations/v1", produces = MediaType.APPLICATION_JSON)
@AspectjLogger
public class LocationTimesExtractController extends AbstractExtractController {

    @Inject
    public LocationTimesExtractController(
            @Named("locationTimesDataExtractService") DataExtractService locationTimesDataExtractService,
            @Named("locationTimesResponseBuilder") ResponseBuilder locationTimesResponseBuilder) {
        super(locationTimesDataExtractService, locationTimesResponseBuilder);
    }

    @Get(value = "/dataextract/times")
    public HttpResponse<DataExtractResponse> getDataExtract()  {
        return super.getDataExtract();
    }

}
