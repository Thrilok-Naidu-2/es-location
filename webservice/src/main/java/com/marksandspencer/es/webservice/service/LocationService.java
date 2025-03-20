package com.marksandspencer.es.webservice.service;


import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationListing;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;

import java.util.List;

public interface LocationService {

    Page<LocationListing> getLocationListing(final Pageable pageable);

    Location getLocationById(final String locationId);

    List<Location> getLocationById(List<String> locationId);

    Location getLocationBySapSiteCode(final String sapSiteCode);

    List<Location> getLocationsBySapSiteCode(final List<String> sapSiteCode);

    boolean existsByLocationId(final String locationId);

    void deleteByLocationId(final String locationId);

    Page<LocationListing> searchLocations(String idRegex, String nameRegex, String salesOrgRegex, Pageable pageable);
}
