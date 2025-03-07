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
public class LocationGroupExtractController extends AbstractExtractController {

    @Inject
    public LocationGroupExtractController(
            @Named("locationGroupDataExtractService") DataExtractService locationGroupDataExtractService,
            @Named("locationGroupResponseBuilder") ResponseBuilder locationGroupResponseBuilder) {
        super(locationGroupDataExtractService, locationGroupResponseBuilder);
    }

    @Get(value = "/dataextract/groups")
    public HttpResponse<DataExtractResponse> getDataExtract()  {
        return super.getDataExtract();
    }

}
