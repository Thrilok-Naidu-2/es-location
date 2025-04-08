package com.marksandspencer.es.webservice.configuration;

import io.micronaut.context.annotation.Configuration;
import io.micronaut.context.annotation.ConfigurationProperties;
import jakarta.inject.Singleton;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.net.URI;

//@Configuration("LocationConfig")
@ConfigurationProperties(value = "location") //subject to correction
public class LocationConfig {
    @NotNull
    private String endpoint;

    @NotBlank
    private String apiKey;

    public void setEndpoint(final String endpoint) {
        this.endpoint = endpoint;
    }

    public URI getEndpoint() {
        return URI.create(endpoint);
    }

    public void setApiKey(final String key) {
        this.apiKey = key;
    }

    public String getApiKey() {
        return apiKey;
    }
}
