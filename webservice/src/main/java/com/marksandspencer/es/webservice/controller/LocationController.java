package com.marksandspencer.es.webservice.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jackson.JsonLoader;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchemaFactory;
import com.github.fge.jsonschema.main.JsonValidator;
import com.marksandspencer.es.webservice.configuration.SpringPaginationMapper;
import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationListing;
import com.marksandspencer.es.webservice.domain.pagination.LocationListingWrapper;
import com.marksandspencer.es.webservice.domain.pagination.LocationResponseWrapper;
import com.marksandspencer.es.webservice.domain.pagination.PaginationWrapper;
import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.domain.wrappers.request.LocationIds;
import com.marksandspencer.es.webservice.domain.wrappers.request.SapSiteCodes;
import com.marksandspencer.es.webservice.domain.wrappers.response.LocationListWrapper;
import com.marksandspencer.es.webservice.domain.wrappers.response.LocationListingListWrapper;
import com.marksandspencer.es.webservice.exception.ValidationException;
import com.marksandspencer.es.webservice.service.LocationService;
import io.micronaut.context.annotation.Value;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Nullable;
import jakarta.inject.Inject;
import jakarta.validation.Valid;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import static io.swagger.v3.oas.annotations.enums.ParameterIn.QUERY;

@Controller(value = "/api/locations", produces = MediaType.APPLICATION_JSON)
public class LocationController {

    private final LocationService locationService;

    private final String locationsSchemaUrl = "/contract/raml/requests/details-locations-locationIds.schema.json";

    private final String sapSchemaUrl = "/contract/raml/requests/details-locations-sapSiteCodes.schema.json";

    @Value("${paging.size.max}")
    private Integer maximumPageSizeForLocation = 1999;

    @Inject
    public SpringPaginationMapper springPaginationMapper;

    public LocationController(final LocationService locationService) {
        this.locationService = locationService;
    }

    //subject to correction
    /**
     * Get {@link LocationListingListWrapper} with optional sorting.
     *
     * @param pageable what to sort by and order in which to sort .i.e asc or dsc.
     * @return {@link LocationListingListWrapper}
     */
    @Operation(summary = "This will return entire Location details available in ES location collection")
    @Parameters({
            @Parameter(name = "page", schema = @Schema(implementation = Integer.class), in = QUERY,
                    description = "Results page you want to retrieve (0..N)"),
            @Parameter(name = "size", schema = @Schema(implementation = Integer.class), in = QUERY,
                    description = "Number of records per page."),
            @Parameter(name = "sort", schema = @Schema(implementation = String.class), in = QUERY,
                    description = "Sorting criteria in the format: property(,asc|desc). "
                            + "Default sort order is ascending. "
                            + "Multiple sort criteria are supported.")})
    @Get(value = "/v1/listing", produces = "application/json")  // done
    public HttpResponse<LocationResponseWrapper> getAllLocations(final Pageable pageable) {
        // Check if the page size exceeds the maximum limit
        if (pageable.getSize() > maximumPageSizeForLocation) {
            throw new ValidationException("Page size has exceeded the maximum limit of " + maximumPageSizeForLocation);
        }

        // Get the paginated list of locations
        Page<LocationListing> locationPage = locationService.getLocationListing(pageable);

        // Convert the Page<LocationListing> to PaginationWrapper<LocationListing>
        PaginationWrapper<LocationListing> paginatedResponse = springPaginationMapper.pagingResponseConverter(locationPage);

        // Create a LocationListingWrapper object that contains the paginated data
        LocationListingWrapper listingWrapper = new LocationListingWrapper(paginatedResponse);

        // Create a LocationResponseWrapper with the "listing" key
        LocationResponseWrapper responseWrapper = new LocationResponseWrapper(listingWrapper);

        // Return the response
        return HttpResponse.ok(responseWrapper);
    }

    /**
     * Search Location.
     *
     * @return {@link LocationListingListWrapper}
     */
    @Operation(summary = "This will return Location Details based on the Location Id(GLN) provided")
    @Get(value = "/v1/search",produces = MediaType.APPLICATION_JSON)
    @Parameters({
            @Parameter(name = "page", schema = @Schema(implementation = Integer.class), in = QUERY,
                    description = "Results page you want to retrieve (0..N)"),
            @Parameter(name = "size", schema = @Schema(implementation = Integer.class), in = QUERY,
                    description = "Number of records per page."),
            @Parameter(name = "sort", schema = @Schema(implementation = String.class), in = QUERY,
                    description = "Sorting criteria in the format: property(,asc|desc). "
                            + "Default sort order is ascending. "
                            + "Multiple sort criteria are supported.")})
//    public HttpResponse<LocationListingListWrapper> searchLocations(
//            final Pageable pageable,
//            @Nullable @QueryValue(value = "locationId") final String idRegex,
//            @Nullable @QueryValue(value = "locationName") final String nameRegex,
//            @Nullable @QueryValue(value = "salesOrganisation") final String salesOrgRegex) {
//        if (pageable.getSize() > maximumPageSizeForLocation) {
//            throw new ValidationException("Page size has exceeded the maximum limit of " + maximumPageSizeForLocation);
//        }
//        return HttpResponse.ok(new LocationListingListWrapper(locationService.searchLocations(idRegex, nameRegex, salesOrgRegex, pageable)));
//    }
    public HttpResponse<LocationListingListWrapper> searchLocations(
            final Pageable pageable,
            @Nullable @QueryValue(value = "locationId") final String idRegex,
            @Nullable @QueryValue(value = "locationName") final String nameRegex,
            @Nullable @QueryValue(value = "salesOrganisation") final String salesOrgRegex) {

        if (pageable.getSize() > maximumPageSizeForLocation) {
            throw new ValidationException("Page size has exceeded the maximum limit of " + maximumPageSizeForLocation);
        }

        Page<LocationListing> locationPage = locationService.searchLocations(idRegex, nameRegex, salesOrgRegex, pageable);
        PaginationWrapper<LocationListing> paginationWrapper = springPaginationMapper.pagingResponseConverter(locationPage);
        return HttpResponse.ok(new LocationListingListWrapper(paginationWrapper));
    }


    //subject to correction
    /**
     * Get {Location} based on LocationId.
     *
     * @param locationId LocationId of location.
     * @return {Location}
     */
    @Operation(summary = "This will return Location details by locationId")
    @Get(value = "/v1/id/{locationId}", produces = "application/json")    // done
    public HttpResponse<Location> getLocationByLocationId(@PathVariable final String locationId) {
        return HttpResponse.ok(locationService.getLocationById(locationId));
    }

    /**
     * Returns a list of the given locations.
     *
     * @param locationIds the location ids.
     * @return {MessageResponse} containing locations detail for the given location.
     */
    @Operation(summary = "This will return Location details by locationId")
    @Post(uris = {"/v1/details", "v1/ids"}, consumes = "application/json", produces = "application/json")  //done
    public HttpResponse getLocations(@Valid @Body final LocationIds locationIds) {
        final MessageResponse msg = new MessageResponse();

        try {

            final ProcessingReport report = getJsonValidationReport(locationIds, LocationIds.class.getResource(this.locationsSchemaUrl));
            if (report.isSuccess()) {
                return HttpResponse.ok(new LocationListWrapper(locationService.getLocationById(locationIds.getLocationId())));
            } else {
                msg.setMessage(report.toString());
                return HttpResponse.badRequest(msg);
            }

        } catch (IOException e) {
            msg.setMessage("Unable to load json schema");
            return HttpResponse.badRequest(msg);
        }
    }

    /**
     * Returns a location matching SapSiteCode.
     *
     * @param sapSiteCode 4 digit code.
     * @return {@link MessageResponse} containing locations detail for the given location.
     */

    @Operation(summary = "This will return Location details by sapSiteCode")
    @Get(value = "/v1/details", produces = "application/json")  // done
    public HttpResponse getSapCodeLocation(@QueryValue(value = "sapSiteCode") final String sapSiteCode) {
        if (sapSiteCode.length() == 4) {
            return HttpResponse.ok(locationService.getLocationBySapSiteCode(sapSiteCode));
        } else {
            final MessageResponse msg = new MessageResponse();
            msg.setMessage("sapSiteCode must be of 4 digits");
            return HttpResponse.badRequest(msg);
        }
    }

    /**
     * Returns a list of the given SapSiteCodes.
     *
     * @param sapSiteCodes the sapSiteCode ids.
     * @return {@link MessageResponse} containing locations detail for the given location.
     */
    @Operation(summary = "This will return Location details by sapSiteCode or sapSiteCodes")
    @Post(uris = {"/v1/details/sapSiteCode", "/v1/details/sapSiteCodes"}, consumes = "application/json", produces = "application/json")  // done
    public HttpResponse getSapCodeLocations(@Valid @Body final SapSiteCodes sapSiteCodes) {
        final MessageResponse msg = new MessageResponse();

        try {

            final ProcessingReport report = getJsonValidationReport(sapSiteCodes, SapSiteCodes.class.getResource(this.sapSchemaUrl));
            if (report.isSuccess()) {
                return HttpResponse.ok(new LocationListWrapper(locationService.getLocationsBySapSiteCode(sapSiteCodes.getSapSiteCode())));
            } else {
                msg.setMessage(report.toString());
                return HttpResponse.badRequest(msg);
            }

        } catch (IOException e) {
            msg.setMessage("Unable to load json schema");
            return HttpResponse.badRequest(msg);
        }
    }

    private ProcessingReport getJsonValidationReport(final Object location, final URL schemaUrl) throws IOException {
        final ObjectMapper mapper = new ObjectMapper();
        final JsonNode schema = JsonLoader.fromURL(schemaUrl);
        final JsonNode node = mapper.valueToTree(location);
        final JsonValidator validator = JsonSchemaFactory.byDefault().getValidator();
        return validator.validateUnchecked(schema, node, true);
    }

}
