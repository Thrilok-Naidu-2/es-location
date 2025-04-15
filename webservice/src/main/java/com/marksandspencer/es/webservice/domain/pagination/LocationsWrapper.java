package com.marksandspencer.es.webservice.domain.pagination;

public class LocationsWrapper {
    private LocationListingWrapper listing;

    public LocationsWrapper(LocationListingWrapper listing) {
        this.listing = listing;
    }

    public LocationListingWrapper getListing() {
        return listing;
    }

    public void setListing(LocationListingWrapper listing) {
        this.listing = listing;
    }
}
