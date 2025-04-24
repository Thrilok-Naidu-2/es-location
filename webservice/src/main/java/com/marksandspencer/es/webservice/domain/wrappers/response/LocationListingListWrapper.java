package com.marksandspencer.es.webservice.domain.wrappers.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonRootName;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.marksandspencer.es.webservice.domain.LocationListing;
import com.marksandspencer.es.webservice.domain.pagination.PaginationWrapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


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
