package com.marksandspencer.es.webservice.service.impl;

import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationListing;
import com.marksandspencer.es.webservice.exception.NoLocationFoundException;
import com.marksandspencer.es.webservice.repository.LocationRepository;
import com.marksandspencer.es.webservice.repository.LocationSearchRepository;
import com.marksandspencer.es.webservice.service.LocationService;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import jakarta.inject.Singleton;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


@Singleton
public class LocationServiceImpl implements LocationService {

    Logger logger = LoggerFactory.getLogger(LocationServiceImpl.class);

    private final LocationRepository locationRepository;

    private final LocationSearchRepository locationSearchRepository;

    public LocationServiceImpl(final LocationRepository locationRepository, final LocationSearchRepository locationSearchRepository) {
        this.locationRepository = locationRepository;
        this.locationSearchRepository = locationSearchRepository;
    }

    @Override
    public Page<LocationListing> getLocationListing(final Pageable pageable) {
        final Page<Location> pageLocation = locationRepository.findAll(pageable);
        return pageLocation.map(this::getListing);
    }

    @Override
    public Location getLocationById(final String locationId) {
        final Location location = locationRepository.findByLocationId(locationId);
        if (location == null) {
            throw new NoLocationFoundException("Location with id " + locationId + " could not be found.");
        }
        return location;
    }

    @Override
    public List<Location> getLocationById(final List<String> locationId) {
        try {
            return locationRepository.findByLocationIdIn(locationId);
        } catch (Exception e) {
            logger.warn("Exception for Location Ids : {}", locationId);
            throw e;
        }
    }

    @Override
    public Location getLocationBySapSiteCode(final String sapSiteCode) {
        final Location location = locationRepository.findBySapSiteCode(sapSiteCode);
        if (location == null) {
            throw new NoLocationFoundException("Location with sapSiteCode " + sapSiteCode + " could not be found.");
        }
        return location;
    }

    @Override
    public List<Location> getLocationsBySapSiteCode(final List<String> sapSiteCodes) {
        try {
            return locationRepository.findBySapSiteCodeIn(sapSiteCodes);
        } catch (Exception e) {
            logger.warn("Exception for sapSiteCodes : {}", sapSiteCodes);
            throw e;
        }
    }

    @Override
    public boolean existsByLocationId(final String locationId) {
        return locationRepository.findByLocationId(locationId) != null && StringUtils.isNotEmpty(locationRepository.findByLocationId(locationId).getLocationId());
    }

    @Override
    public void deleteByLocationId(final String locationId) {
        locationRepository.deleteById(locationId);
    }

    @Override
    public Page<LocationListing> searchLocations(final String idRegex, final String nameRegex, final String salesOrgRegex, final Pageable pageable) {
        Page<Location> pageLocation = null;

        pageLocation = locationSearchRepository.findByParamsMatchRegex(idRegex, nameRegex, salesOrgRegex, pageable);

        return pageLocation.map(this::getListing);
    }

    private LocationListing getListing(final Location location) {
        LocationListing listing = new LocationListing(location.getLocationId(), location.getLocationName(), location.getLocationDescription());
        listing.setLegacyShortDesc(location.getLegacyShortDesc());
        listing.setSapSiteCode(location.getSapSiteCode());
        listing.setSalesOrganisation(location.getSalesOrganisation());
        listing.setLocationType(location.getLocationType());
        return listing;
    }

    private void save(final Location location) {
        locationRepository.save(location);
    }

}