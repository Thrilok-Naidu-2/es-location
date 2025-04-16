package com.marksandspencer.es.webservice.configuration;

import io.micronaut.context.annotation.Context;
import io.micronaut.context.annotation.Value;
import jakarta.annotation.PostConstruct;

@Context
public class ApplicationConfig {

    public static String staticCollectionName;

    public static String staticLocationTimesCollection;

    public static String staticLocationGroupCollection;

    public static String staticLocationTimesUiCollection;

    @PostConstruct
    public void init() {
        staticCollectionName = collectionName;
        staticLocationTimesCollection = locationTimesCollection;
        staticLocationGroupCollection = locationGroupCollection;
        staticLocationTimesUiCollection = locationTimesUiCollection;
    }

    @Value("${micronaut.data.mongodb.collectionName}")
    private String collectionName;

    @Value("${micronaut.data.mongodb.locationTimesCollection}")
    private String locationTimesCollection;

    @Value("${micronaut.data.mongodb.locationGroupCollection}")
    private String locationGroupCollection;

    @Value("${micronaut.data.mongodb.locationTimesUICollection}")
    private String locationTimesUiCollection;


    public static String getCollectionName() {
        return staticCollectionName;
    }

    public void setCollectionName(final String collectionName) {
        this.collectionName = collectionName;
    }

    public static String getLocationTimesCollection() {
        return staticLocationTimesCollection;
    }

    public void setLocationTimesCollection(final String locationTimesCollection) {
        this.locationTimesCollection = locationTimesCollection;
    }

    public static String getLocationGroupCollection() {
        return staticLocationGroupCollection;
    }

    public void setLocationGroupCollection(String locationGroupCollection) {
        this.locationGroupCollection = locationGroupCollection;
    }

    public static String getLocationTimesUiCollection() {
        return staticLocationTimesUiCollection;
    }

    public void setLocationTimesUiCollection(String locationTimesUiCollection) {
        this.locationTimesUiCollection = locationTimesUiCollection;
    }

}