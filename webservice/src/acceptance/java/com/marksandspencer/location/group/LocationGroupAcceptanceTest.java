package com.marksandspencer.location.group;

import com.marksandspencer.es.webservice.service.LocationGroupService;
import com.marksandspencer.location.config.AcceptanceTestSetup;
import com.marksandspencer.location.testdata.LocationGroupFactory;
import com.mongodb.MongoException;
import io.micronaut.context.annotation.Property;
import io.micronaut.context.annotation.Value;
import io.micronaut.core.util.StringUtils;
import io.micronaut.test.annotation.MockBean;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Acceptance test spins up an application server, with mocked out downstream calls, and tests via
 * REST calls. This wil be for checking the data itself is as expected.
 */

@MicronautTest(transactional = false)
@Property(name = "micronaut.config-client.enabled", value = StringUtils.FALSE)
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class LocationGroupAcceptanceTest extends AcceptanceTestSetup {

    @Value("${micronaut.server.port}")
    private int port;

    private String baseUrl = "http://localhost:";

    private String locationServiceUri = "/api/locations/v1/";

    private final String getLocationGroupById = "locationgroup/";

    @MockBean(LocationGroupService.class)
    public LocationGroupService locationGroupService = mock(LocationGroupService.class);

    private final String mockLocationGroupId = "0000000001874";

    private final RestAssuredConfig relaxedValidationConfig = RestAssured.config().sslConfig(new SSLConfig().relaxedHTTPSValidation());

    private static final String APPLICATION_NAME_HEADER = "Application-Name";

    private static final String TEST_HEADER = "Test";


    @Test
    public void shouldGetLocationGroups() {
        final String path = baseUrl + port + locationServiceUri + getLocationGroupById + mockLocationGroupId;
        when(locationGroupService.getLocationGroupById(mockLocationGroupId)).thenReturn(LocationGroupFactory.getLocationGroup());

        given()
                .header(APPLICATION_NAME_HEADER, TEST_HEADER)
                .config(relaxedValidationConfig)
                .contentType(ContentType.JSON)
                .get(path)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .body("ID", equalTo(mockLocationGroupId));

        verify(locationGroupService, times(1)).getLocationGroupById(anyString());
    }


}
