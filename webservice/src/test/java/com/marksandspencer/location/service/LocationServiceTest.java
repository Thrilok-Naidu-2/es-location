package com.marksandspencer.location.service;


import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationEnums;
import com.marksandspencer.es.webservice.domain.LocationListing;
import com.marksandspencer.es.webservice.exception.NoLocationFoundException;
import com.marksandspencer.es.webservice.factory.LocationFactory;
import com.marksandspencer.es.webservice.repository.LocationRepository;
import com.marksandspencer.es.webservice.repository.LocationSearchRepository;
import com.marksandspencer.es.webservice.service.impl.LocationServiceImpl;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class LocationServiceTest {

    private static final String LOCATION_ID = "0000000178945";

    private static final String NAME = "Donnington";

    private static final String SALES_ORGANISATION = "1000";

    private static final String DESCRIPTION = "London";

    private static final String CATEGORY = "Food - Hall";

    private final String mockLocationId1 = "378945";

    private final String mockLocationId2 = "17281945";

    private final String mockLocationId3 = "198099";

    private final String mockLocationId4 = "1980999989";

    private final String mockSapSiteCode = "1234";

    private final List<String> mockSapSiteCodes = Arrays.asList(mockSapSiteCode, mockSapSiteCode, mockSapSiteCode, mockSapSiteCode);

    private final List<String> mockLocationIds = Arrays.asList(mockLocationId1, mockLocationId2, mockLocationId3, mockLocationId4);

    @Test
    public void shouldGetLocationByLocationId() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findByLocationId(LOCATION_ID)).thenReturn(LocationFactory.getLocation());

        final Location location = locationService.getLocationById(LOCATION_ID);

        assertNotNull(location);
        assertThat(location.getLocationId(), is(LOCATION_ID));
        assertThat(location.getLocationName(), is(NAME));
        assertThat(location.getLocationCategory(), is(LocationEnums.LocationCategory.DISTRIBUTION_CENTER));
    }

    @Test
    public void shouldThrowNoLocationFoundException() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        final String id = LocationFactory.getLocation().getLocationId();
        when(locationRepository.findByLocationId(id)).thenReturn(null);

        try {
            locationService.getLocationById(id);
            fail("Expected an exception to be thrown as the location does not exist");
        } catch (NoLocationFoundException e) {
            assertTrue(e.getMessage().equalsIgnoreCase("Location with id " + id + " could not be found."));
        }
    }


    @Test
    public void shouldDeleteLocationByLocationId() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        //when(locationRepository.findByLocationId(LOCATION_ID)).thenReturn(LocationFactory.getLocation());

        locationService.deleteByLocationId(LOCATION_ID);

        verify(locationRepository, atLeastOnce()).deleteById(LOCATION_ID);
    }

    @Test
    public void shouldCheckIfLocationExistsByLocationId_IsTrue() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findByLocationId(LOCATION_ID)).thenReturn(LocationFactory.getLocation());

        final boolean exists = locationService.existsByLocationId(LOCATION_ID);

        assertThat(exists, is(true));
    }

    @Test
    public void shouldCheckIfLocationExistsByLocationId_IsFalse() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findByLocationId("999999")).thenReturn(null);

        final boolean exists = locationService.existsByLocationId("999999");

        assertThat(exists, is(false));
    }

    @Test
    public void shouldGetLocationListing() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findAll((Pageable) null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.getLocationListing(null);
        Mockito.verify(locationRepository, times(1)).findAll((Pageable) null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationsByLocationId() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findByLocationIdIn(mockLocationIds)).thenReturn(LocationFactory.getLocationsList());

        final List<Location> locationListings = locationService.getLocationById(mockLocationIds);

        assertEquals(4, locationListings.size());
    }

    @Test
    public void shouldGetLocationBySapSiteCode() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findBySapSiteCode(mockSapSiteCode)).thenReturn(LocationFactory.getLocation());

        final Location location = locationService.getLocationBySapSiteCode(mockSapSiteCode);

        assertNotNull(location);
        assertThat(location.getLocationId(), is(LOCATION_ID));
        assertThat(location.getLocationName(), is(NAME));
        assertThat(location.getLocationCategory(), is(LocationEnums.LocationCategory.DISTRIBUTION_CENTER));
    }

    @Test
    public void shouldGetLocationBySapSiteCodeNoLocationFoundException() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findBySapSiteCode(mockSapSiteCode)).thenReturn(null);

        try {
            locationService.getLocationBySapSiteCode(mockSapSiteCode);
            fail("Expected an exception to be thrown as the location does not exist");
        } catch (NoLocationFoundException e) {
            assertTrue(e.getMessage().equalsIgnoreCase("Location with sapSiteCode " + mockSapSiteCode + " could not be found."));
        }
    }

    @Test
    public void shouldGetLocationsBySapSiteCode() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findBySapSiteCodeIn(mockSapSiteCodes)).thenReturn(LocationFactory.getLocationsList());

        final List<Location> locationListings = locationService.getLocationsBySapSiteCode(mockSapSiteCodes);
        assertEquals(4, locationListings.size());
    }

    @Test
    public void shouldGetLocationListingFromLocationIdRegex() {
        final String regex = "1234";
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(regex, null, null, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(regex, null, null, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(regex, null, null, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromLocationNameRegex() {
        final String regex = "oxford circus";
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(null, regex, null, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(null, regex, null, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(null, regex, null, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromSearch() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(null, null, null, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(null, null, null, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(null, null, null, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromLocationNameRegexAndLocationIdRegex() {
        final String regexName = "oxford circus";
        final String regexId = "1234";
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(regexId, regexName, null, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(regexId, regexName, null, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(regexId, regexName, null, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromSalesOrganisationRegex() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(null, null, SALES_ORGANISATION, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(null, null, SALES_ORGANISATION, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(null, null, SALES_ORGANISATION, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromLocationIdAndSalesOrganisationRegex() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(LOCATION_ID, null, SALES_ORGANISATION, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(LOCATION_ID, null, SALES_ORGANISATION, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(LOCATION_ID, null, SALES_ORGANISATION, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromLocationNameAndSalesOrganisationRegex() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(null, NAME, SALES_ORGANISATION, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(null, NAME, SALES_ORGANISATION, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(null, NAME, SALES_ORGANISATION, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationListingFromLocationIdAndLocationNameAndSalesOrganisationRegex() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationSearchRepository.findByParamsMatchRegex(LOCATION_ID, NAME, SALES_ORGANISATION, null)).thenReturn(LocationFactory.getLocations());
        final Page<LocationListing> locationListings = locationService.searchLocations(LOCATION_ID, NAME, SALES_ORGANISATION, null);
        Mockito.verify(locationSearchRepository, times(1)).findByParamsMatchRegex(LOCATION_ID, NAME, SALES_ORGANISATION, null);
        assertEquals(4, locationListings.getNumberOfElements());
    }

    @Test
    public void shouldGetLocationTypeByLocationId() {
        final LocationRepository locationRepository = mock(LocationRepository.class);
        final LocationSearchRepository locationSearchRepository = mock(LocationSearchRepository.class);
        final LocationServiceImpl locationService = new LocationServiceImpl(locationRepository, locationSearchRepository);
        when(locationRepository.findByLocationIdIn(mockLocationIds)).thenReturn(LocationFactory.getLocationsList());

        final List<Location> locationListings = locationService.getLocationById(mockLocationIds);
        assertEquals(LocationEnums.LocationType.AMBIENT_ONLY_DC, locationListings.get(0).getLocationType());
        assertEquals(LocationEnums.LocationType.BP_STORE, locationListings.get(1).getLocationType());
        assertEquals(LocationEnums.LocationType.CAFE, locationListings.get(2).getLocationType());
        assertEquals(LocationEnums.LocationType.BP_NETHERLANDS, locationListings.get(3).getLocationType());
    }
}
