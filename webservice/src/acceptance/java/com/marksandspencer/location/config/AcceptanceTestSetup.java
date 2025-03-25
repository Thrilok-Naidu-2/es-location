package com.marksandspencer.location.config;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.util.CollectionUtils;
import io.micronaut.test.support.TestPropertyProvider;
import org.junit.jupiter.api.TestInstance;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

import java.time.Duration;
import java.util.Map;

import static java.time.temporal.ChronoUnit.SECONDS;

@Testcontainers
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AcceptanceTestSetup implements TestPropertyProvider {

    @Container
    private static GenericContainer mongoDBContainer;

    static {
        mongoDBContainer =  new GenericContainer(DockerImageName.parse("mnsesieunacr01.azurecr.io/container-tests/mongo:5.0.28"))
                .withExposedPorts(27017)
                .withReuse(true)
                .withStartupTimeout(Duration.of(60, SECONDS));
        mongoDBContainer.setPrivilegedMode(true);
        mongoDBContainer.waitingFor(Wait.forListeningPort()); //subject to correction
        mongoDBContainer.start();
    }

    @Override
    public @NonNull Map<String, String> getProperties() {
        return CollectionUtils.mapOf(
                "mongodb.uri", String.format("mongodb://%s:%s/dev-es-0001", mongoDBContainer.getHost(), mongoDBContainer.getMappedPort(27017))
        );
    }
}