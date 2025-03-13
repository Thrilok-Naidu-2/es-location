package com.marksandspencer.dataextract.configuration;

import io.micronaut.context.annotation.Value;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Singleton;

@Singleton
public class ApplicationConfig {

    public static String staticDataExtractStatusCollectionName;

    /**
     * This is used in the LocationTime persistence class when setting the name of the collection in the database.
     */
    @Value("${micronaut.data.mongodb.dataExtractStatusCollectionName}")
    private String dataExtractStatusCollectionName;

    @PostConstruct
    public void init() {
        staticDataExtractStatusCollectionName = dataExtractStatusCollectionName;
    }

    /**
     * This is used in the Location persistence class when setting the name of the collection in the database.
     */
    @Value("${micronaut.data.mongodb.collectionName}")
    private String collectionName;

    @Value("${micronaut.data.mongodb.locationTimesCollection}")
    private String locationTimesCollection;

    @Value("${micronaut.data.mongodb.locationGroupCollection}")
    private String locationGroupCollection;

    @Value("${micronaut.data.mongodb.locationGroupMasterCollectionName}")
    private String locationGroupMasterCollectionName;

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(final String collectionName) {
        this.collectionName = collectionName;
    }

    public static String getDataExtractStatusCollectionName() {
        return staticDataExtractStatusCollectionName;
    }

    public String getLocationTimesCollection() {
        return locationTimesCollection;
    }

    public void setLocationTimesCollection(final String locationTimesCollection) {
        this.locationTimesCollection = locationTimesCollection;
    }

    public String getLocationGroupCollection() {
        return locationGroupCollection;
    }

    public void setLocationGroupCollection(String locationGroupCollection) {
        this.locationGroupCollection = locationGroupCollection;
    }

    public String getLocationGroupMasterCollectionName() {
        return locationGroupMasterCollectionName;
    }

    public void setLocationGroupMasterCollectionName(String locationGroupMasterCollectionName) {
        this.locationGroupMasterCollectionName = locationGroupMasterCollectionName;
    }

}
