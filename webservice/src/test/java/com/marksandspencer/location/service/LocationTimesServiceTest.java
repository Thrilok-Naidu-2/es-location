package com.marksandspencer.location.service;


import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import com.marksandspencer.es.webservice.exception.NoLocationTimesFoundException;
import com.marksandspencer.es.webservice.repository.LocationTimesRepository;
import com.marksandspencer.es.webservice.service.impl.LocationTimesServiceImpl;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Optional;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class LocationTimesServiceTest {

    private static final String LOCATION_ID = "5012068013798";

    private LocationTimesRepository locationTimesRepository = mock(LocationTimesRepository.class);

    private LocationTimesServiceImpl locationTimesService = new LocationTimesServiceImpl(locationTimesRepository);

    @Test
    public void shouldGetLocationTimesByLocationId() {
        LocationTimes defaultLocationTimes = LocationTimesTestDataFactory.getDefaultLocationTimes();
        String locationId = defaultLocationTimes.getLocationId();
        when(locationTimesRepository.findById(locationId)).thenReturn(Optional.of(defaultLocationTimes));
        final LocationTimes locationTimes = locationTimesService.getLocationTimesById(locationId);
        assertThat(locationTimes, equalTo(defaultLocationTimes));
    }

    @Test
    public void shouldGetNoLocationTimesExceptionForMissingTimes() {
        when(locationTimesRepository.findById(LOCATION_ID)).thenReturn(Optional.ofNullable(null));
        locationTimesService = new LocationTimesServiceImpl(locationTimesRepository);
        assertThrows(NoLocationTimesFoundException.class, () -> locationTimesService.getLocationTimesById(LOCATION_ID));
    }
}
