package com.marksandspencer.es.webservice.controller;

import com.marksandspencer.es.webservice.domain.LocationGroup;
import com.marksandspencer.es.webservice.service.LocationGroupService;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;

@Controller(value = "/api/locations", produces = MediaType.APPLICATION_JSON)
public class LocationGroupController {

    @Inject
    private LocationGroupService locationGroupService;

    //subject to correction
    /**
     * Get {LocationGroup} based on LocationId.
     *
     * @param locationId LocationId of location.
     * @return {@link LocationGroup}
     */
    @Operation(summary = "This will return locationgroups by locationId.")
    @Get(value = "/v1/locationgroup/{locationId}", produces = MediaType.APPLICATION_JSON)
    public HttpResponse<LocationGroup> getLocationGroupById(@PathVariable final String locationId) {
        return HttpResponse.ok(locationGroupService.getLocationGroupById(locationId));
    }

}
