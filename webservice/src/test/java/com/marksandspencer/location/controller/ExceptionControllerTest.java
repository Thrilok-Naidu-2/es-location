package com.marksandspencer.location.controller;

import com.marksandspencer.es.webservice.configuration.LocationConfig;
import com.marksandspencer.es.webservice.service.LocationService;
import com.marksandspencer.es.webservice.service.LocationTimesUIService;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.specification.RequestSpecification;
import jakarta.inject.Inject;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.mockito.Mockito.mock;

@MicronautTest(transactional = false)
public class ExceptionControllerTest {

    @Inject
    private LocationConfig locationConfig;

    @MockBean(LocationService.class)
    public LocationService locationService = mock(LocationService.class);

    @MockBean(LocationTimesUIService.class)
    public LocationTimesUIService locationTimesUIService = mock(LocationTimesUIService.class);

    @Inject
    RequestSpecification spec;

    private String path;

    private static final RestAssuredConfig relaxedValidationConfig = RestAssured.config()
            .sslConfig(new SSLConfig().relaxedHTTPSValidation());

    /**
     * Pre-test method to prepare the endpoint for the tests.
     */
    @BeforeEach
    public void setup() {
        path = locationConfig.getEndpoint() + "/api";
    }

    @Test
    public void throwsXmlNotAcceptable() {
        spec.config(relaxedValidationConfig)
                .accept("application/xml")
                .when()
                .get(path + "/locations/v1/listing")
                .then()
                .statusCode(HttpStatus.SC_NOT_ACCEPTABLE);
    }

    @Test
    public void testNoResourceFoundJson() {
        spec.config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .get(path + "/wrong")
                .then()
                .statusCode(HttpStatus.SC_NOT_FOUND)
                .body(matchesJsonSchemaInClasspath("contract/raml/common/common-error-response.schema.json"));
    }

    @Test
    public void testNoMethodTypeJson() {
        spec.config(relaxedValidationConfig)
                .accept("application/json")
                .when()
                .patch(path + "/locations/v1/id/locId")
                .then()
                .statusCode(HttpStatus.SC_METHOD_NOT_ALLOWED);
    }
}
