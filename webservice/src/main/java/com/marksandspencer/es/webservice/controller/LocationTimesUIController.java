package com.marksandspencer.es.webservice.controller;

import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.service.LocationTimesUIService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.swagger.v3.oas.annotations.Operation;

@Controller(value = "/api/locations", produces = MediaType.APPLICATION_JSON)
public class LocationTimesUIController {

    private final LocationTimesUIService locationTimesUIService;

    public LocationTimesUIController(final LocationTimesUIService locationTimesUIService) {
        this.locationTimesUIService = locationTimesUIService;
    }

    // subject to correction
    /**
     * Returns  locationTimes for the given location id.
     *
     * @param sapSiteCode the location id.
     * @return {MessageResponse} containing locationTimes detail for the given location.
     */


    @Operation(summary = "This will return location times by sapSiteCode.")
    @Get(value = "/v1/times/sapSiteCode/{sapSiteCode}", produces = MediaType.APPLICATION_JSON)
    public HttpResponse<LocationTimesUI> getLocationTimesBysapSiteCode(@PathVariable final String sapSiteCode) {
        return HttpResponse.ok(locationTimesUIService.getLocationTimesBysapSiteCode(sapSiteCode));
    }

    @Operation(summary = "This will return location times by locationId.")
    @Post(value = "/v1/times/updateLocation/")
    public HttpResponse<MessageResponse> updateLocationData(@Body final LocationTimesUI locationTimesUI) {
        return HttpResponse.ok(locationTimesUIService.updateLocationData(locationTimesUI));
    }


}
