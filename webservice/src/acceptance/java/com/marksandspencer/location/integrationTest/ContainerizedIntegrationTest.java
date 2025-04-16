package com.marksandspencer.location.integrationTest;


import com.marksandspencer.es.webservice.configuration.LocationConfig;
import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationGroup;
import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import com.marksandspencer.es.webservice.factory.LocationFactory;
import com.marksandspencer.es.webservice.repository.LocationGroupRepository;
import com.marksandspencer.es.webservice.repository.LocationRepository;
import com.marksandspencer.es.webservice.repository.LocationTimesRepository;
import com.marksandspencer.es.webservice.repository.LocationTimesUIRepository;
import com.marksandspencer.location.config.AcceptanceTestSetup;
import com.marksandspencer.location.testdata.LocationGroupFactory;
import com.marksandspencer.location.testdata.LocationTimesTestDataFactory;
import com.marksandspencer.location.testdata.LocationTimesUIFactory;
import io.micronaut.context.annotation.Property;
import io.micronaut.context.annotation.Value;
import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.util.StringUtils;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.micronaut.test.support.TestPropertyProvider;
import io.micronaut.transaction.annotation.Transactional;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import org.junit.jupiter.api.*;

import javax.swing.table.TableRowSorter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.mock;


/**
 * These tests are to check the whole pipeline, from populating the database to what the API returns.
 */
@MicronautTest(transactional = false)
@Property(name = "micronaut.config-client.enabled", value = StringUtils.FALSE)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ContainerizedIntegrationTest extends AcceptanceTestSetup {

    private static final String V1 = "v1/";

    private static final String DEFAULT_LOCATION_ID = LocationFactory.DEFAULT_LOCATION_ID;

    @Inject
    private LocationTimesRepository locationTimesRepository;

    @Inject
    private LocationRepository locationRepository;

    @Inject
    private LocationGroupRepository locationGroupRepository;

    @Inject
    private LocationTimesUIRepository locationTimesUIRepository; //added for getLocationUpdate test clean up

    @Inject
    private LocationConfig locationConfig;

    @Value("${micronaut.server.port}")
    private int port;

    private String path;

    private final String getLocationPathId = "id/";

    private final String locationTimesPath = "times/";

    private final String sapSiteCodePath = "sapSiteCode/";

    private int initialData;

    private List<Location> newlyCreatedLocations;

    private List<LocationGroup> newlyCreatedLocationGroups;

    private Location testService = buildTestService();

    private List<LocationTimes> newlyCreatedLocationTimes;

    private LocationTimes testLocationTimes = buildLocationTimesTestData();

    private LocationTimesUI testLocationTimesUI = buildLocationTimesUITestData();

    private String mockLocationId = "0000000000001";

    private String mockLocationName = "Do";

    private String mockSalesOrganisation = "1000";

    private static final String APPLICATION_NAME_HEADER = "Application-Name";

    private static final String TEST_HEADER = "Test";

    private LocationGroup locationGroup = LocationGroupFactory.getLocationGroup();

    private Location buildTestService() {
        return LocationFactory.getLocation();
    }

    private LocationTimes buildLocationTimesTestData() {
        return LocationTimesTestDataFactory.getDefaultLocationTimes();
    }

    private LocationTimesUI buildLocationTimesUITestData() {
        return LocationTimesTestDataFactory.getDefaultLocationTimesUI();
    }

    private final RestAssuredConfig relaxedValidationConfig = RestAssured.config().sslConfig(new SSLConfig().relaxedHTTPSValidation());

    @BeforeAll
    public void setup() {
        path = locationConfig.getEndpoint() + ":" + port + "/api/locations/";
        newlyCreatedLocations = new ArrayList<>();

        initialData = (int) locationRepository.count();
        locationRepository.save(testService);
        newlyCreatedLocations.add(testService);

        newlyCreatedLocationTimes = new ArrayList<>();

        locationTimesRepository.save(testLocationTimes);
        newlyCreatedLocationTimes.add(testLocationTimes);

        newlyCreatedLocationGroups = new ArrayList<>();
        locationGroupRepository.save(locationGroup);
        newlyCreatedLocationGroups.add(locationGroup);

        locationTimesUIRepository.deleteByLocationId(LocationTimesTestDataFactory.getDefaultLocationTimesUI().getLocationId());
    }

    @AfterAll
    public void tearDown() {
        if (newlyCreatedLocations != null && newlyCreatedLocations.size() > 0) {
            locationRepository.deleteAll(newlyCreatedLocations);
        }

        if (newlyCreatedLocationTimes != null && newlyCreatedLocationTimes.size() > 0) {
            locationTimesRepository.deleteAll(newlyCreatedLocationTimes);
        }

        if (newlyCreatedLocationGroups != null && !newlyCreatedLocationGroups.isEmpty()) {
            locationGroupRepository.deleteAll(newlyCreatedLocationGroups);
        }
    }


    // subject to correction - Disabled but still look into the issue
    @Disabled
    @Test
    public void getsLocations() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .accept("application/json").config(relaxedValidationConfig)
                .when()
                .get(path + V1 + "listing")
                .then()
                .statusCode(200)
                .body("locations.listing.totalElements", equalTo(initialData + 1)); // subject to correction
    }

    @Test
    public void getsLocationById() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + getLocationPathId + testService.getLocationId())
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-200.schema.json"));
    }

    @Test
    public void getLocationsByLocationIds() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .header("Content-Type", "application/json")
                .config(relaxedValidationConfig)
                .accept("application/json")
                .body("{\"locationId\":[\"" + DEFAULT_LOCATION_ID + "\",\"fakeid*!_***&&&&\"]}")
                .when()
                .post(path + V1 + "details")
                .then()
                .statusCode(200)
                .body("locations.size()", equalTo(1))
                .body("locations[0].locationId", equalTo(DEFAULT_LOCATION_ID));
    }

    @Test
    public void searchLocations() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + "search?locationId=" + mockLocationId + "&locationName=" + mockLocationName)
                .then()
                .statusCode(200);
    }

    @Test
    public void searchLocationsBySalesOrganisation() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + "search?locationId=" + mockLocationId + "&locationName=" + mockLocationName + "&salesOrganisation=" + mockSalesOrganisation)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-locations-listings-paging-200.schema.json"));
    }

    @Test
    public void getLocationTimesBysapSiteCode() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + locationTimesPath + sapSiteCodePath + testLocationTimesUI.getSapSiteCode())
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/location-times-ui.schema.json"));
    }


    @Test
    public void getLocationUpdate() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .header("Content-Type", "application/json")
                .config(relaxedValidationConfig)
                .accept("application/json")
                .body(buildLocationTimesUITestData())
                .when()
                .post(path + V1 + locationTimesPath + "updateLocation/")
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/location-times-ui.schema.json"));

    }


    //subject to correction : Should implement error handling for no found case etc.
    @Test
    public void getLocationTimesById() {
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + locationTimesPath + testLocationTimes.getLocationId())
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-times-200.schema.json"));
    }

    @Test
    public void getLocationGroupById() {
        final String locationGroupId = "0000000001874";
        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .when()
                .get(path + V1 + "locationgroup/" + locationGroupId)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("contract/raml/responses/get-location-group-200.example.json"));
    }
}
