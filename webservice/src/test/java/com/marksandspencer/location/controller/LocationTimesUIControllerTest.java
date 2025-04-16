package com.marksandspencer.location.controller;

import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.exception.NoLocationTimesFoundException;
import com.marksandspencer.es.webservice.service.LocationTimesUIService;
import com.marksandspencer.es.webservice.service.impl.LocationTimesUIServiceImpl;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import com.mongodb.MongoException;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import io.micronaut.http.HttpStatus;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@MicronautTest(transactional = false)
public class LocationTimesUIControllerTest {

    private static final String LOCATION_PATH = "/api/locations/v1/times/sapSiteCode/";

    private static final String LOCATION_UPDATE_PATH = "/api/locations/v1/times/updateLocation/";

    private final String mockedSapSiteCode = "0106";

    private final String message = "message";

    @Inject
    LocationTimesUIService locationTimesUIService;

    @Inject
    RequestSpecification spec;

    private static final MessageResponse locationPostSuccess = new MessageResponse("location has successfully been updated");

    @MockBean(LocationTimesUIService.class)
    LocationTimesUIService mockLocationTimesUIService() {
        return mock(LocationTimesUIServiceImpl.class);
    }

    @Test
    public void shouldGetLocationTimesForJson() {
        when(locationTimesUIService.getLocationTimesBysapSiteCode(mockedSapSiteCode)).thenReturn(LocationTimesTestDataFactory.getDefaultLocationTimesUI());

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.OK.getCode());
    }

    @Test
    public void shouldGetNotAcceptableForGetLocationTimesByIdForXml() {
        spec
                .accept("application/xml")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.NOT_ACCEPTABLE.getCode());
    }

    @Test
    public void shouldGet404ForUnavailableLocationTimesByLocationId() {
        when(locationTimesUIService.getLocationTimesBysapSiteCode(mockedSapSiteCode)).thenThrow(new NoLocationTimesFoundException("sapsitecode with id " + mockedSapSiteCode + " could not be found."));

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.NOT_FOUND.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"));
    }

    @Test
    public void shouldGetGenericInternalServerErrorFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be hidden from client but logged";
        when(locationTimesUIService.getLocationTimesBysapSiteCode(anyString())).thenThrow(new MongoException(errorMessage)); //subject to correction - check existing springboot test case response

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .and().body(message, containsString(HttpStatus.INTERNAL_SERVER_ERROR.getReason()))
                .and().body(message, not(containsString(errorMessage)));
    }

    /*@Test
    public void shouldGetErrorFromResponseEntityExceptionHandler() {
        when(locationTimesUIService.getLocationTimesBysapSiteCode(anyString())).thenThrow(new RuntimeException()); //subject to correction

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.SERVICE_UNAVAILABLE.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .and().body(message, containsString(HttpStatus.SERVICE_UNAVAILABLE.getReason()));
    }*/

    @Test
    public void shouldGetErrorWithDetailFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be returned to client in body";
        when(locationTimesUIService.getLocationTimesBysapSiteCode(anyString())).thenThrow(new NoLocationTimesFoundException(errorMessage));

        spec
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedSapSiteCode)
                .then()
                .statusCode(HttpStatus.NOT_FOUND.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .and().body(message, containsString("Error Reference"))
                .and().body(message, containsString(errorMessage));
    }

    @Test
    public void shouldUpdateLocation() {
        when(locationTimesUIService.updateLocationData(LocationTimesTestDataFactory.getDefaultLocationTimesUI())).thenReturn(locationPostSuccess);

        spec
                .contentType(ContentType.JSON)
                .body(LocationTimesTestDataFactory.getDefaultLocationTimesUI())
                .when()
                .post(LOCATION_UPDATE_PATH)
                .then()
                .statusCode(HttpStatus.OK.getCode());
    }
}