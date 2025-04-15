package com.marksandspencer.es.webservice.domain.pagination;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"listing"})
public class LocationResponseWrapper {
    private LocationsWrapper locations;

    public LocationResponseWrapper(LocationsWrapper locations) {
        this.locations = locations;
    }

    public LocationsWrapper getLocations() {
        return locations;
    }

    public void setLocations(LocationsWrapper locations) {
        this.locations = locations;
    }
}


//public class LocationResponseWrapper {
//
//    private LocationListingWrapper listing;
//
//    public LocationResponseWrapper(LocationListingWrapper listing) {
//        this.listing = listing;
//    }
//}
