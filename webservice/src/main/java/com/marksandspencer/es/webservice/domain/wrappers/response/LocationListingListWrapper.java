package com.marksandspencer.es.webservice.domain.wrappers.response;

import com.fasterxml.jackson.annotation.*;
import com.marksandspencer.es.webservice.domain.LocationListing;
import com.marksandspencer.es.webservice.domain.pagination.PaginationWrapper;
import io.micronaut.data.model.Page;
import lombok.*;


/**
 * This is a class to create a list of LocationListing objects.
 * Wrappers are used to be able to return XML.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "listing"
        })
@JsonRootName(value = "locations")
// the below two lines put a wrapper around the json
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.WRAPPER_OBJECT)
@JsonTypeName("locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LocationListingListWrapper {

    @JsonProperty("listing")
    private PaginationWrapper<LocationListing> listing;

}
