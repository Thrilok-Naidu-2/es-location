package com.marksandspencer.es.webservice.service.impl;

import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import com.marksandspencer.es.webservice.exception.NoLocationTimesFoundException;
import com.marksandspencer.es.webservice.repository.LocationTimesRepository;
import com.marksandspencer.es.webservice.service.LocationTimesService;
import jakarta.inject.Singleton;

import java.util.Optional;

@Singleton
public class LocationTimesServiceImpl implements LocationTimesService {

    private final LocationTimesRepository locationTimesRepository;

    public LocationTimesServiceImpl(final LocationTimesRepository locationTimesRepository) {
        this.locationTimesRepository = locationTimesRepository;
    }

    //subject to correction : Should implement error handling for not found case etc.
    @Override
    public LocationTimes getLocationTimesById(final String locationId) {
        final Optional<LocationTimes> optionalLocationTimes = locationTimesRepository.findById(locationId);
        if (!optionalLocationTimes.isPresent()) {
            throw new NoLocationTimesFoundException("Location Times with location id " + locationId + " could not be found.");
        }
        return optionalLocationTimes.get();
    }

}