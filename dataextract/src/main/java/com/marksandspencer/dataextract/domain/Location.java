package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "locationId",
        "sapSiteCode",
        "locationDescription",
        "locationName",
        "telephone",
        "email",
        "address",
        "locationProfile",
        "locationCategory",
        "currencyCode",
        "language",
        "longitude",
        "latitude",
        "locationManagerId",
        "locationOpeningDate",
        "locationOpenForDeliveriesDate",
        "locationClosingDate",
        "timeZoneOffset",
        "locationStatus",
        "legacyShortDesc",
        "facilities",
        "salesOrganisation",
        "distributionChannel",
        "priceList",
        "hfssFlag",
        "hfssDate",
        "stockMaintainInd"
        })
@MappedEntity("location-v2")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Location {

    @JsonProperty
    @Id
    @MappedProperty(value = "_id")
    private String locationId;

    @JsonProperty
    private String sapSiteCode;

    @JsonProperty
    private LocalDate locationOpeningDate;

    @JsonProperty
    private LocalDate locationClosingDate;

    @JsonProperty
    private String timeZoneOffset;

    @JsonProperty
    private String currencyCode;

    @JsonProperty
    private String language;

    @JsonProperty
    private LocalDate locationOpenForDeliveriesDate;

    @JsonProperty
    private String locationManagerId;

    @JsonProperty
    private LocationStatus locationStatus;

    @JsonProperty
    private String locationName;

    @JsonProperty
    private String latitude;

    @JsonProperty
    private String longitude;

    @JsonProperty
    private String locationDescription;

    @JsonProperty
    private Telephone telephone;

    @JsonProperty
    private Email email;

    @JsonProperty
    private Address address;

    @JsonProperty
    private LocationEnums.LocationProfile locationProfile;

    @JsonProperty
    private LocationEnums.LocationCategory locationCategory;

    @JsonProperty
    private String legacyShortDesc;

    @JsonProperty
    private Facilities facilities;

    @JsonProperty
    private String salesOrganisation;

    @JsonProperty
    private String distributionChannel;

    @JsonProperty
    private String priceList;

    @JsonProperty
    private String hfssFlag;

    @JsonProperty
    private LocalDate hfssDate;

    @JsonProperty
    private String operatorId;

    @JsonProperty("cHType")
    private LocationEnums.CHType clothingAndHomeType;

    @JsonProperty
    private LocationEnums.FoodType foodType;

    @JsonProperty
    private LocationEnums.LocationType locationType;

    @JsonProperty
    private List<StockMaintainIndicator> stockMaintainInd;

    @Data
    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    public static class Email {

        @JsonProperty
        private String emailAddress;

        @JsonProperty
        private LocationEnums.ContactLocationType emailType;

    }
}
