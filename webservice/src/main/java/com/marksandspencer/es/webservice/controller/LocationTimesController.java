package com.marksandspencer.es.webservice.controller;

import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import com.marksandspencer.es.webservice.service.LocationTimesService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.swagger.v3.oas.annotations.Operation;

@Controller(value = "/api/locations", produces = MediaType.APPLICATION_JSON)
public class LocationTimesController {

    private final LocationTimesService locationTimesService;

    public LocationTimesController(final LocationTimesService locationTimesService) {
        this.locationTimesService = locationTimesService;
    }

    // subject to correction
    /**
     * Returns  locationTimes for the given location id.
     *
     * @param locationId the location id.
     * @return {MessageResponse} containing locationTimes detail for the given location.
     */
    @Operation(summary = "This will return location times by locationId.")
    @Get(value = "/v1/times/{locationId}", produces = MediaType.APPLICATION_JSON)
    public HttpResponse<LocationTimes> getLocationTimes(@PathVariable final String locationId) {
        return HttpResponse.ok(locationTimesService.getLocationTimesById(locationId));
    }

}
