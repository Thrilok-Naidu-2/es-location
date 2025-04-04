package com.marksandspencer.location.service;

import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.exception.NoSapSiteCodeFoundException;
import com.marksandspencer.es.webservice.repository.LocationTimesUIRepository;
import com.marksandspencer.es.webservice.service.impl.LocationTimesUIServiceImpl;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.matchesPattern;
import static org.hamcrest.Matchers.startsWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


public class LocationTimesServiceUITest {

    private static final String sapSiteCode = "0071";

    private LocationTimesUIRepository locationTimesUIRepository = mock(LocationTimesUIRepository.class);

    private LocationTimesUIServiceImpl locationTimesServiceUI = new LocationTimesUIServiceImpl(locationTimesUIRepository);

    @Test
    public void shouldGetLocationTimesByLocationId() {
        LocationTimesUI defaultLocationTimesUI = LocationTimesTestDataFactory.getDefaultLocationTimesUI();
        String sapSiteCode = defaultLocationTimesUI.getSapSiteCode();
        when(locationTimesUIRepository.findBySapSiteCode(sapSiteCode)).thenReturn(defaultLocationTimesUI);
        final LocationTimesUI locationTimesUI = locationTimesServiceUI.getLocationTimesBysapSiteCode(sapSiteCode);
        assertThat(locationTimesUI, equalTo(defaultLocationTimesUI));
    }

    @Test
    public void shouldGetNoLocationTimesExceptionForMissingTimes() {
        when(locationTimesUIRepository.findBySapSiteCode(sapSiteCode)).thenReturn(null);
        locationTimesServiceUI = new LocationTimesUIServiceImpl(locationTimesUIRepository);
        assertThrows(NoSapSiteCodeFoundException.class, () -> locationTimesServiceUI.getLocationTimesBysapSiteCode(sapSiteCode));
    }

    @Test
    public void shouldUpdateLocation() {
        final MessageResponse messageResponse = locationTimesServiceUI.updateLocationData(LocationTimesTestDataFactory.getDefaultLocationTimesUI());

        String actualMessage = messageResponse.getMessage();

        assertThat(actualMessage, startsWith("Location has successfully been updated : Error Reference: "));

        String uuidPart = actualMessage.replace("Location has successfully been updated : Error Reference: ", "");
        assertThat(uuidPart, matchesPattern("^[a-f0-9\\-]{36}$"));
    }
}
