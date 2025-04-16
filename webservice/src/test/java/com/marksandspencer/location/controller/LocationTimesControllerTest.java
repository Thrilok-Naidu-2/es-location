package com.marksandspencer.location.controller;


import com.marksandspencer.es.webservice.controller.LocationTimesController;
import com.marksandspencer.es.webservice.exception.NoLocationTimesFoundException;
import com.marksandspencer.es.webservice.service.LocationTimesService;
import com.marksandspencer.es.webservice.service.impl.LocationTimesServiceImpl;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import com.mongodb.MongoException;
import io.micronaut.http.HttpStatus;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@MicronautTest(transactional = false)
public class LocationTimesControllerTest {

    private static final String LOCATION_PATH = "/api/locations/v1/times/";

    private final String mockedLocationId = "5012068013798";

    private final String message = "message";

    @Inject
    LocationTimesService locationTimesService;

    @Inject
    RequestSpecification spec;

    @MockBean(LocationTimesServiceImpl.class)
    LocationTimesService locationTimesService() {
        return mock(LocationTimesServiceImpl.class);
    }

    private static final RestAssuredConfig relaxedValidationConfig = RestAssured.config()
            .sslConfig(new SSLConfig().relaxedHTTPSValidation());

    @Test
    public void shouldGetLocationTimesForJson() {
        when(locationTimesService.getLocationTimesById(mockedLocationId)).thenReturn(LocationTimesTestDataFactory.getDefaultLocationTimes());

        spec
                .config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.OK.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-times-200.schema.json"));
    }

    @Test
    public void shouldGetNotAcceptableForGetLocationTimesByIdForXml() {
        spec
                .config(relaxedValidationConfig)
                .accept("application/xml")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.NOT_ACCEPTABLE.getCode());
    }

    @Test
    public void shouldGet404ForUnavailableLocationTimesByLocationId() {
        when(locationTimesService.getLocationTimesById(mockedLocationId))
                .thenThrow(new NoLocationTimesFoundException("No locationTimes with location ID " + mockedLocationId + " found."));

        spec
                .config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.NOT_FOUND.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"));
    }

    @Test
    public void shouldGetGenericInternalServerErrorFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be hidden from client but logged";
        when(locationTimesService.getLocationTimesById(anyString())).thenThrow(new MongoException(errorMessage));

        spec
                .config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString(HttpStatus.INTERNAL_SERVER_ERROR.getReason()))
                .body(message, not(containsString(errorMessage)));
    }

    /*@Test
    public void shouldGetErrorFromResponseEntityExceptionHandler() {
        when(locationTimesService.getLocationTimesById(anyString())).thenThrow(new RuntimeException()); //subject to correction

        spec
                .config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.SERVICE_UNAVAILABLE.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString(HttpStatus.SERVICE_UNAVAILABLE.getReason()));
    }*/

    @Test
    public void shouldGetErrorWithDetailFromCustomExceptionHandler() {
        String errorMessage = "test error message that should be returned to client in body";
        when(locationTimesService.getLocationTimesById(anyString())).thenThrow(new NoLocationTimesFoundException(errorMessage));

        spec
                .config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(LOCATION_PATH + mockedLocationId)
                .then()
                .statusCode(HttpStatus.NOT_FOUND.getCode())
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"))
                .body(message, containsString("Error Reference"))
                .body(message, containsString(errorMessage));
    }
}
