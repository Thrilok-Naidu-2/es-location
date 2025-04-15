package com.marksandspencer.location.controller;

import com.marksandspencer.es.webservice.exception.NoLocationFoundException;
import com.marksandspencer.es.webservice.exception.ValidationException;
import com.marksandspencer.es.webservice.factory.LocationFactory;
import com.marksandspencer.es.webservice.service.LocationService;
import com.marksandspencer.es.webservice.service.impl.LocationServiceImpl;
import com.marksandspencer.location.utils.CommonUtils;
import com.mongodb.MongoException;
import io.micronaut.context.annotation.Requires;
import io.micronaut.core.util.StringUtils;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@MicronautTest
//@Requires(property = "mockito.test.enabled", defaultValue = StringUtils.FALSE, value = StringUtils.TRUE)
public class LocationControllerTest {

    private static final String LOCATION_PATH = "/api/locations/v1/";

    private static final String getLocationPathId = "id/";

    private static final String getLocationPathName = "name/";

    private static final int MAXIMUM_POST_ELEMENTS = 100;

    public static final String CONTRACT_RAML_RESPONSES_GET_LOCATIONS_200_SCHEMA_JSON = "contract/raml/responses/get-locations-200.schema.json";

    public static final String NEW_LINE = "\n}";

    private final String mockedLocationId = "000000001234";

    private final String locationName = "Donnington";

    private final String salesOrganisation = "6060";

    private final String pageRequestPageAndSize = "&page=0&size=2";

    private final String urlGetByIds = "details";

    private final String listing = "listing";

    private final String message = "message";

    private final String getLocationsListingsPaging200SchemaJson = "contract/raml/responses/get-locations-listings-paging-200.schema.json";

    @Inject
    private LocationService locationService;

    @Inject
    RequestSpecification spec;

    @MockBean(LocationService.class)
    LocationService myService() {
        return mock(LocationServiceImpl.class);
    }

    @Test
    public void shouldGetLocationListingForJson() {
        when(locationService.getLocationListing(any())).thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + listing)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-locations-listings-paging-200.schema.json"));
    }

    //subject to correction
    @Test
    public void shouldGetBadRequestForPageSizeExceedingMaxLimitForGetAllLocations() {
        Integer maximumPageSizeForLocation = 1999;
        when(locationService.getLocationListing(any())).thenThrow(new ValidationException("Page size has exceeded the maximum limit of " + maximumPageSizeForLocation));
        spec
                .accept("application/json")
                .queryParam("size", "2000")
                .when()
                .get(LOCATION_PATH + listing)
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }

    @Test
    public void shouldGetLocationByIdForJson() {
        when(locationService.getLocationById(mockedLocationId)).thenReturn(LocationFactory.getLocation());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + getLocationPathId + mockedLocationId)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-200.schema.json"));
    }

    @Test
    public void shouldGetNotAcceptableForGetLocationByIdForXml() {
        spec
                .accept("application/xml")
                .when()
                .get(LOCATION_PATH + getLocationPathId + mockedLocationId)
                .then()
                .statusCode(HttpStatus.SC_NOT_ACCEPTABLE);
    }

    @Test
    public void shouldGet404ForUnavailableProductByProductId() {
        when(locationService.getLocationById(mockedLocationId))
                .thenThrow(new NoLocationFoundException("No location with location ID " + mockedLocationId + " found."));

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + getLocationPathId + mockedLocationId)
                .then()
                .statusCode(HttpStatus.SC_NOT_FOUND)
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"));
    }

    @Test
    public void shouldGetLocationsByLocationId() {
        when(locationService.getLocationById(anyList())).thenReturn(LocationFactory.getLocationsList());

        spec
                .contentType("application/json")
                .body("{\"locationId\":[\"1\",\"2\"]" + NEW_LINE)
                .when()
                .post(LOCATION_PATH + urlGetByIds)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(CONTRACT_RAML_RESPONSES_GET_LOCATIONS_200_SCHEMA_JSON));

        verify(locationService, times(1)).getLocationById(anyList());
    }

    @Test
    public void shouldGetLocationsByLocationIdWithNewUri() {
        when(locationService.getLocationById(anyList())).thenReturn(LocationFactory.getLocationsList());

        spec
                .contentType("application/json")
                .body("{\"locationId\":[\"1\",\"2\"]" + NEW_LINE)
                .when()
                .post(LOCATION_PATH + "ids")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(CONTRACT_RAML_RESPONSES_GET_LOCATIONS_200_SCHEMA_JSON));

        verify(locationService, times(1)).getLocationById(anyList());
    }

    @Test
    public void shouldGetNotAcceptableForGetLocationsByLocationIdForXmlResponse() {
        spec
                .accept("application/xml")
                .contentType("application/json")
                .body("{\"locationId\":[\"1\",\"2\"]" + NEW_LINE)
                .when()
                .post(LOCATION_PATH + urlGetByIds)
                .then()
                .statusCode(HttpStatus.SC_NOT_ACCEPTABLE);
    }

    @Test
    public void shouldGetBadRequestForPostingTooManyLocationIds() {
        final String locationIds = CommonUtils.generateJsonList(getInvalidNumberOfPostElements());

        spec
                .contentType("application/json")
                .body("{\"locationId\":" + locationIds + "}")
                .when()
                .post(LOCATION_PATH + urlGetByIds)
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }

    @Test
    public void shouldFindByLocationNameMatchesRegexAndLocationIdMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any())).thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationId=" + mockedLocationId + "&locationName=" + locationName + pageRequestPageAndSize)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(mockedLocationId), eq(locationName), eq(null), any());
    }


    //subject to correction - fix later - pending
    /*@Test
    public void shouldGetBadRequestForPageSizeExceedingMaxLimitForSearchLocations() {
        Integer maximumPageSizeForLocation = 1999;
        when(locationService.getLocationListing(any())).thenThrow(new ValidationException("Page size has exceeded the maximum limit of " + maximumPageSizeForLocation));
        spec
                .accept("application/json")
                .queryParam("size", "2000")
                .when()
                .get(LOCATION_PATH + "search?locationId=" + mockedLocationId + "&locationName=")
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }*/

    @Test
    public void shouldFindByLocationNameMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any())).thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationName=" + locationName + "&page=0&size=2")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(null), eq(locationName), eq(null), any());
    }

    @Test
    public void shouldFindByLocationIdMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any())).thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationId=" + mockedLocationId + "&page=0&size=2")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(mockedLocationId), eq(null), eq(null), any());
    }


    @Test
    public void shouldFindBySalesOrganisationMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any())).thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?salesOrganisation=" + salesOrganisation + pageRequestPageAndSize)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(null), eq(null), eq(salesOrganisation), any());
    }


    @Test
    public void shouldFindByLocationIdAndSalesOrganisationMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any()))
                .thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationId=" + mockedLocationId + "&salesOrganisation=" + salesOrganisation + pageRequestPageAndSize)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(mockedLocationId), eq(null), eq(salesOrganisation), any());
    }

    @Test
    public void shouldFindByLocationNameAndSalesOrganisationMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any()))
                .thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationName=" + locationName + "&salesOrganisation=" + salesOrganisation + pageRequestPageAndSize)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(null), eq(locationName), eq(salesOrganisation), any());
    }

    @Test
    public void shouldFindByLocationIdAndLocationNameAndSalesOrganisationMatchesRegexForJson() {
        when(locationService.searchLocations(any(), any(), any(), any()))
                .thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?locationId=" + mockedLocationId + "&locationName=" + locationName + "&salesOrganisation=" + salesOrganisation + pageRequestPageAndSize)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(mockedLocationId), eq(locationName), eq(salesOrganisation), any());
    }

    @Test
    public void shouldFindAllLocationsForJson() {
        when(locationService.searchLocations(any(), any(), any(), any()))
                .thenReturn(LocationFactory.getLocationListPage());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "search?page=0&size=2")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(getLocationsListingsPaging200SchemaJson));

        verify(locationService, times(1)).searchLocations(eq(null), eq(null), eq(null), any());
    }


    @Test
    public void shouldFindLocationWithSapSiteCodeForJson() {
        when(locationService.getLocationBySapSiteCode("6444")).thenReturn(LocationFactory.getLocation());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "details?sapSiteCode=6444")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-200.schema.json"));
    }

    @Test
    public void shouldGiveBadRequestforSapSiteCodeNotLength4() {
        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + "details?sapSiteCode=64")
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }

    @Test
    public void shouldFindLocationsWithSapSiteCodesForJson() {
        when(locationService.getLocationsBySapSiteCode(anyList()))
                .thenReturn(LocationFactory.getLocationsList());

        spec
                .accept("application/json")
                .contentType("application/json")
                .body("{\"sapSiteCode\":[\"1\",\"2\"]" + NEW_LINE)
                .when()
                .post(LOCATION_PATH + "details/sapSiteCode")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(CONTRACT_RAML_RESPONSES_GET_LOCATIONS_200_SCHEMA_JSON));
    }

    @Test
    public void shouldFindLocationsWithSapSiteCodesWithNewUri() {
        when(locationService.getLocationsBySapSiteCode(anyList()))
                .thenReturn(LocationFactory.getLocationsList());

        spec
                .accept("application/json")
                .contentType("application/json")
                .body("{\"sapSiteCode\":[\"1\",\"2\"]" + NEW_LINE)
                .when()
                .post(LOCATION_PATH + "details/sapSiteCodes")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body(matchesJsonSchemaInClasspath(CONTRACT_RAML_RESPONSES_GET_LOCATIONS_200_SCHEMA_JSON));
    }

    @Test
    public void shouldGiveBadRequestForPostingTooManySapSiteCodes() {
        final String sapSiteCodes = CommonUtils.generateJsonList(getInvalidNumberOfPostElements());

        spec
                .accept("application/json")
                .contentType("application/json")
                .body("{\"sapSiteCode\":" + sapSiteCodes + "}")
                .when()
                .post(LOCATION_PATH + "details/sapSiteCode")
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST);
    }


    @Test
    public void shouldGetGenericInternalServerErrorFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be hidden from client but logged";
        when(locationService.getLocationListing(any())).thenThrow(new MongoException(errorMessage));

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + listing)
                .then()
                .statusCode(HttpStatus.SC_INTERNAL_SERVER_ERROR)
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString("Internal Server Error"))
                .body(message, not(containsString(errorMessage)));
    }

    /*@Test
    public void shouldGetErrorFromResponseEntityExceptionHandler() {
        when(locationService.getLocationListing(any())).thenThrow(new RuntimeException()); // subject to correction

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + listing)
                .then()
                .statusCode(HttpStatus.SC_SERVICE_UNAVAILABLE)
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString("Service Unavailable"));
    }*/

    @Test
    public void shouldGetErrorWithDetailFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be returned to client in body";
        when(locationService.getLocationListing(any())).thenThrow(new NoLocationFoundException(errorMessage));

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + listing)
                .then()
                .statusCode(HttpStatus.SC_NOT_FOUND)
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString("Error Reference"))
                .body(message, containsString(errorMessage));
    }


    private int getInvalidNumberOfPostElements() {
        return MAXIMUM_POST_ELEMENTS + 1;
    }

}