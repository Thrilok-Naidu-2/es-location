package com.marksandspencer.es.webservice.service.impl;


import com.marksandspencer.es.webservice.domain.LocationGroup;
import com.marksandspencer.es.webservice.repository.LocationGroupRepository;
import com.marksandspencer.es.webservice.service.LocationGroupService;
import jakarta.inject.Singleton;

@Singleton
public class LocationGroupServiceImpl implements LocationGroupService {

    private LocationGroupRepository locationGroupRepository;

    public LocationGroupServiceImpl(LocationGroupRepository locationGroupRepository) {
        this.locationGroupRepository = locationGroupRepository;
    }

    @Override
    public LocationGroup getLocationGroupById(final String locationGroupId) {
        return locationGroupRepository.findByLocationGroupId(locationGroupId);
    }

}