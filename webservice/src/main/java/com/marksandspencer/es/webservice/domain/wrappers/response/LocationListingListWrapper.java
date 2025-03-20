package com.marksandspencer.es.webservice.domain.wrappers.response;

import com.fasterxml.jackson.annotation.*;
import com.marksandspencer.es.webservice.domain.LocationListing;
import io.micronaut.data.model.Page;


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
public class LocationListingListWrapper {

    @JsonProperty("listing")
    private Page<LocationListing> listing;

    public LocationListingListWrapper() {
    }

    public LocationListingListWrapper(final Page<LocationListing> listing) {
        this.listing = listing;
    }

    public Page<LocationListing> getListing() {
        return listing;
    }

    public void setListing(final Page<LocationListing> listing) {
        this.listing = listing;
    }

    @Override
    public String toString() {
        return "LocationListingListWrapper{"
                + "listing="
                + listing.toString()
                + '}';
    }
}
