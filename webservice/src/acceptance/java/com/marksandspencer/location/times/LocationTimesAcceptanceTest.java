package com.marksandspencer.location.times;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.marksandspencer.es.webservice.configuration.LocationConfig;
import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import com.marksandspencer.es.webservice.repository.LocationTimesRepository;
import com.marksandspencer.location.config.AcceptanceTestSetup;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import io.micronaut.context.annotation.Property;
import io.micronaut.context.annotation.Value;
import io.micronaut.core.util.StringUtils;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.ValidatableResponse;
import jakarta.inject.Inject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Acceptance test spins up an application server, with mocked out downstream calls, and tests via
 * REST calls. This will be for checking the data itself is as expected.
 */
@MicronautTest(transactional = false)
@Property(name = "micronaut.config-client.enabled", value = StringUtils.FALSE)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LocationTimesAcceptanceTest extends AcceptanceTestSetup {

    @Value("${micronaut.server.port}")
    private int port;

    @Inject
    public LocationConfig locationConfig;

    @Inject
    public LocationTimesRepository locationTimesRepository;

    private static final String LOCATION_TIMES_SERVICE_URI = "/api/locations/v1/times/";

    private static final int HTTP_CODE_OK = 200;

    private static final String CONTENT_SCHEMA_JSON = "contract/raml/responses/location-times.schema.json";

    private static final String NO_TRADING_HOURS_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-no-trading-hours.example.json";

    private static final String EMPTY_TRADING_HOURS_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-empty-trading-hours.example.json";

    private static final String NO_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-no-exception.example.json";

    private static final String ONE_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-one-exception.example.json";

    private static final String MORE_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-more-exceptions.example.json";

    private static final String BASE_WITH_NO_TIME_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-base-with-no-time.example.json";

    private static final String NO_EXCEPTION_START_OR_END_TIME_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-no-exception_start_or_end_time.example.json";

    private static final String FEW_DAYS_NOT_SET_IN_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-few-days-not-set-in-exception.example.json";

    private static final String NO_EXCEPTION_START_AND_END_TIME_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-no-exception_start_and_end_time.example.json";

    private static final String NULL_DAYS_SET_IN_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-null_days-in-exception.example.json";

    private static final String NO_DAYS_SET_IN_EXCEPTION_FORMAT_JSON = "com/marksandspencer/location/times/get-location-times-no_days-in-exception.example.json";

    private static final String APPLICATION_NAME_HEADER = "Application-Name";

    private static final String TEST_HEADER = "Test";

    private List<LocationTimes> testEntities;

    @BeforeEach
    public void setup() {
        locationTimesRepository.deleteAll();
        testEntities = new ArrayList<>();
    }

    @AfterEach
    public void tearDown() {
        locationTimesRepository.deleteAll(testEntities);
    }

    @Test
    public void shouldGetLocationTimesForNoTradingHours() throws Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoTradingHours();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NO_TRADING_HOURS_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForEmptyTradingHours() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithEmptyTradingHours();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, EMPTY_TRADING_HOURS_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForNoException() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoException();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NO_EXCEPTION_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForOneException() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithOneException();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, ONE_EXCEPTION_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForMoreExceptions() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithMoreExceptions();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, MORE_EXCEPTION_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForBaseWithNoTime() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoTimeInBase();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, BASE_WITH_NO_TIME_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForNoExceptionStartOrEndTime() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoExceptionStartOrEndTime();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NO_EXCEPTION_START_OR_END_TIME_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForFewDaysNotSetInException() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithFewDaysNotSetInException();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, FEW_DAYS_NOT_SET_IN_EXCEPTION_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForNoExceptionStartAndEndTime() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoExceptionStartAndEndTime();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NO_EXCEPTION_START_AND_END_TIME_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForNullDaysSetInException() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNullDaysSetInException();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NULL_DAYS_SET_IN_EXCEPTION_FORMAT_JSON);
    }

    @Test
    public void shouldGetLocationTimesForNoDaysSetInException() throws  Exception {
        LocationTimes testEntity = LocationTimesTestDataFactory.createLocationTimesWithNoDaysSetInException();

        ValidatableResponse responseContent = saveAndGetLocationTimesWithCorrectSchema(testEntity);

        assertJsonEquality(responseContent, NO_DAYS_SET_IN_EXCEPTION_FORMAT_JSON);
    }


    private ValidatableResponse saveAndGetLocationTimesWithCorrectSchema(LocationTimes testEntity) {
        createTestEntities(testEntity);
        return getLocationTimesWithCorrectSchema(testEntity.getLocationId());
    }

    private ValidatableResponse getLocationTimesWithCorrectSchema(String locationId) {
        return given()
                .header("Application-Name", "Test")
                .when()
                .get(getUrl(locationId))
                .then()
                .statusCode(HTTP_CODE_OK)
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath(CONTENT_SCHEMA_JSON));
    }

    private void assertJsonEquality(ValidatableResponse responseContent, String expectedFormatPath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        // Load expected JSON from classpath file
        InputStream is = getClass().getClassLoader().getResourceAsStream(expectedFormatPath);
        if (is == null) {
            throw new IllegalArgumentException("Could not load resource: " + expectedFormatPath);
        }

        JsonNode expectedJson = mapper.readTree(is);
        JsonNode actualJson = mapper.readTree(responseContent.extract().asString());

        // Compare the actual and expected JSON objects. The comparison will be structural (not order-sensitive).
        assertEquals(expectedJson, actualJson, "Actual response JSON structure/values do not match expected.");
    }

    private String getUrl(String locationId) {
        return locationConfig.getEndpoint() + ":" + port + LOCATION_TIMES_SERVICE_URI + locationId;
    }

    private void createTestEntities(LocationTimes testEntity) {
        locationTimesRepository.save(testEntity);
        testEntities.add(testEntity);
    }
}