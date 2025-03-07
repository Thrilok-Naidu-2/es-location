package com.marksandspencer.dataextract.domain;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
//import com.fasterxml.jackson.databind.annotation.JsonSerialize;
//import com.marksandspencer.utils.json.serializer.CustomLocalDateIsoSerializer;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.marksandspencer.dataextract.utils.json.serializer.CustomLocalDateIsoSerializer;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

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
//@MappedEntity("Location_v1_devkafka_2")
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
    //@MappedProperty(value = "sapSiteCode")
    private String sapSiteCode;

    @JsonProperty
    //@MappedProperty(value = "locationOpeningDate")
    //@JsonSerialize(as = CustomLocalDateIsoSerializer.class)
    private LocalDate locationOpeningDate;

    @JsonProperty
    //@MappedProperty(value = "locationClosingDate")
    //@JsonSerialize(as = CustomLocalDateIsoSerializer.class)
    private LocalDate locationClosingDate;

    @JsonProperty
    //@MappedProperty(value = "timeZoneOffset")
    private String timeZoneOffset;

    @JsonProperty
    //@MappedProperty(value = "currencyCode")
    private String currencyCode;

    @JsonProperty
    //@MappedProperty(value = "language")
    private String language;

    @JsonProperty
    //@MappedProperty(value = "locationOpenForDeliveriesDate")
    //@JsonSerialize(as = CustomLocalDateIsoSerializer.class)
    private LocalDate locationOpenForDeliveriesDate;

    @JsonProperty
    //@MappedProperty(value = "locationManagerId")
    private String locationManagerId;

    @JsonProperty
    //@MappedProperty(value = "locationStatus")
    private LocationStatus locationStatus;

    @JsonProperty
    //@MappedProperty(value = "locationName")
    private String locationName;

    @JsonProperty
    //@MappedProperty(value = "latitude")
    private String latitude;

    @JsonProperty
    //@MappedProperty(value = "longitude")
    private String longitude;

    @JsonProperty
    //@MappedProperty(value = "locationDescription")
    private String locationDescription;

    @JsonProperty
    //@MappedProperty(value = "telephone")
    private Telephone telephone;

    @JsonProperty
    //@MappedProperty(value = "email")
    private Email email;

    @JsonProperty
    //@MappedProperty(value = "address")
    private Address address;

    @JsonProperty
    //@MappedProperty(value = "locationProfile")
    private LocationEnums.LocationProfile locationProfile;

    @JsonProperty
    //@MappedProperty(value = "locationCategory")
    private LocationEnums.LocationCategory locationCategory;

    @JsonProperty
    //@MappedProperty(value = "legacyShortDesc")
    private String legacyShortDesc;

    @JsonProperty
    //@MappedProperty(value = "facilities")
    private Facilities facilities;

    @JsonProperty
    //@MappedProperty(value = "salesOrganisation")
    private String salesOrganisation;

    @JsonProperty
    //@MappedProperty(value = "distributionChannel")
    private String distributionChannel;

    @JsonProperty
    //@MappedProperty(value = "priceList")
    private String priceList;

    @JsonProperty
    //@MappedProperty(value = "hfssFlag")
    private String hfssFlag;

    @JsonProperty
    //@MappedProperty(value = "hfssDate")
    //@JsonSerialize(as = CustomLocalDateIsoSerializer.class)
    private LocalDate hfssDate;

    @JsonProperty
    //@MappedProperty(value = "operatorId")
    private String operatorId;

    @JsonProperty("cHType")
    //@MappedProperty(value = "cHType")
    private LocationEnums.CHType clothingAndHomeType;

    @JsonProperty
    //@MappedProperty(value = "foodType")
    private LocationEnums.FoodType foodType;

    @JsonProperty
    //@MappedProperty(value = "locationType")
    private LocationEnums.LocationType locationType;

    @JsonProperty
    //@MappedProperty(value = "stockMaintainInd")
    private List<StockMaintainIndicator> stockMaintainInd;

    public String getLocationId() {
        return locationId;
    }

    //subject to review
//    public void setLocationId(final String locationId) {
//        this.locationId = locationId;
//    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getSapSiteCode() {
        return sapSiteCode;
    }

    public void setSapSiteCode(final String sapSiteCode) {
        this.sapSiteCode = sapSiteCode;
    }

    public LocalDate getLocationOpeningDate() {
        return locationOpeningDate;
    }

    public void setLocationOpeningDate(final LocalDate locationOpeningDate) {
        this.locationOpeningDate = locationOpeningDate;
    }

    public LocalDate getLocationClosingDate() {
        return locationClosingDate;
    }

    public void setLocationClosingDate(final LocalDate locationClosingDate) {
        this.locationClosingDate = locationClosingDate;
    }

    public LocationEnums.FoodType getFoodType() {
        return foodType;
    }

    public void setFoodType(LocationEnums.FoodType foodType) {
        this.foodType = foodType;
    }


    public LocationEnums.LocationType getLocationType() {
        return locationType;
    }

    public void setLocationType(LocationEnums.LocationType locationType) {
        this.locationType = locationType;
    }

    public String getTimeZoneOffset() {
        return timeZoneOffset;
    }

    public void setTimeZoneOffset(final String timeZoneOffset) {
        this.timeZoneOffset = timeZoneOffset;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(final String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public LocalDate getLocationOpenForDeliveriesDate() {
        return locationOpenForDeliveriesDate;
    }

    public void setLocationOpenForDeliveriesDate(final LocalDate locationOpenForDeliveriesDate) {
        this.locationOpenForDeliveriesDate = locationOpenForDeliveriesDate;
    }

    public String getLocationManagerId() {
        return locationManagerId;
    }

    public void setLocationManagerId(final String locationManagerId) {
        this.locationManagerId = locationManagerId;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(final String locationName) {
        this.locationName = locationName;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(final String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(final String longitude) {
        this.longitude = longitude;
    }

    public String getLocationDescription() {
        return locationDescription;
    }

    public void setLocationDescription(final String locationDescription) {
        this.locationDescription = locationDescription;
    }

    public LocationEnums.LocationCategory getLocationCategory() {
        return locationCategory;
    }

    public void setLocationCategory(final LocationEnums.LocationCategory locationCategory) {
        this.locationCategory = locationCategory;
    }

    public LocationStatus getLocationStatus() {
        return locationStatus;
    }

    public void setLocationStatus(final LocationStatus locationStatus) {
        this.locationStatus = locationStatus;
    }

    public Telephone getTelephone() {
        return telephone;
    }

    public void setTelephone(final Telephone telephone) {
        this.telephone = telephone;
    }

    public Email getEmail() {
        return email;
    }

    public void setEmail(final Email email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(final Address address) {
        this.address = address;
    }

    public LocationEnums.LocationProfile getLocationProfile() {
        return locationProfile;
    }

    public void setLocationProfile(final LocationEnums.LocationProfile locationProfile) {
        this.locationProfile = locationProfile;
    }

    public String getLegacyShortDesc() {
        return legacyShortDesc;
    }

    public void setLegacyShortDesc(final String legacyShortDesc) {
        this.legacyShortDesc = legacyShortDesc;
    }

    public Facilities getFacilities() {
        return facilities;
    }

    public void setFacilities(final Facilities facilities) {
        this.facilities = facilities;
    }

    public String getSalesOrganisation() {
        return salesOrganisation;
    }

    public void setSalesOrganisation(String salesOrganisation) {
        this.salesOrganisation = salesOrganisation;
    }

    public String getDistributionChannel() {
        return distributionChannel;
    }

    public void setDistributionChannel(String distributionChannel) {
        this.distributionChannel = distributionChannel;
    }

    public String getPriceList() {
        return priceList;
    }

    public void setPriceList(String priceList) {
        this.priceList = priceList;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public LocationEnums.CHType getClothingAndHomeType() {
        return clothingAndHomeType;
    }

    public void setClothingAndHomeType(LocationEnums.CHType clothingAndHomeType) {
        this.clothingAndHomeType = clothingAndHomeType;
    }

    public List<StockMaintainIndicator> getStockMaintainInd() {
        return stockMaintainInd;
    }

    public void setStockMaintainInd(final List<StockMaintainIndicator> stockMaintainInd) {
        this.stockMaintainInd = stockMaintainInd;
    }

    public String getHfssFlag() {
        return hfssFlag;
    }

    public void setHfssFlag(String hfssFlag) {
        this.hfssFlag = hfssFlag;
    }

    public LocalDate getHfssDate() {
        return hfssDate;
    }

    public void setHfssDate(LocalDate hfssDate) {
        this.hfssDate = hfssDate;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        final Location location = (Location) o;

        return new EqualsBuilder()
                .append(locationId, location.locationId)
                .append(sapSiteCode, location.sapSiteCode)
                .append(locationOpeningDate, location.locationOpeningDate)
                .append(locationClosingDate, location.locationClosingDate)
                .append(timeZoneOffset, location.timeZoneOffset)
                .append(currencyCode, location.currencyCode)
                .append(language, location.language)
                .append(locationOpenForDeliveriesDate, location.locationOpenForDeliveriesDate)
                .append(locationManagerId, location.locationManagerId)
                .append(locationStatus, location.locationStatus)
                .append(locationName, location.locationName)
                .append(latitude, location.latitude)
                .append(longitude, location.longitude)
                .append(locationDescription, location.locationDescription)
                .append(locationCategory, location.locationCategory)
                .append(telephone, location.telephone)
                .append(email, location.email)
                .append(address, location.address)
                .append(locationProfile, location.locationProfile)
                .append(legacyShortDesc, location.legacyShortDesc)
                .append(facilities, location.facilities)
                .append(salesOrganisation, location.salesOrganisation)
                .append(distributionChannel, location.distributionChannel)
                .append(priceList, location.priceList)
                .append(hfssFlag, location.hfssFlag)
                .append(hfssDate, location.hfssDate)
                .append(operatorId, location.operatorId)
                .append(clothingAndHomeType, location.clothingAndHomeType)
                .append(foodType, location.foodType)
                .append(locationType, location.locationType)
                .append(stockMaintainInd, location.stockMaintainInd)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(locationId)
                .append(locationOpeningDate)
                .append(locationClosingDate)
                .append(timeZoneOffset)
                .append(currencyCode)
                .append(language)
                .append(locationOpenForDeliveriesDate)
                .append(locationManagerId)
                .append(locationStatus)
                .append(locationName)
                .append(latitude)
                .append(longitude)
                .append(locationDescription)
                .append(locationCategory)
                .append(telephone)
                .append(email)
                .append(address)
                .append(locationProfile)
                .append(legacyShortDesc)
                .append(facilities)
                .append(salesOrganisation)
                .append(distributionChannel)
                .append(priceList)
                .append(hfssFlag)
                .append(hfssDate)
                .append(operatorId)
                .append(clothingAndHomeType)
                .append(foodType)
                .append(locationType)
                .append(stockMaintainInd)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("locationId", locationId)
                .append("sapSiteCode", sapSiteCode)
                .append("locationOpeningDate", locationOpeningDate)
                .append("locationClosingDate", locationClosingDate)
                .append("timeZoneOffset", timeZoneOffset)
                .append("currencyCode", currencyCode)
                .append("language", language)
                .append("locationOpenForDeliveriesDate", locationOpenForDeliveriesDate)
                .append("locationManagerId", locationManagerId)
                .append("locationStatus", locationStatus)
                .append("locationName", locationName)
                .append("latitude", latitude)
                .append("longitude", longitude)
                .append("locationDescription", locationDescription)
                .append("telephone", telephone)
                .append("email", email)
                .append("address", address)
                .append("locationProfile", locationProfile)
                .append("locationCategory", locationCategory)
                .append("legacyShortDesc", legacyShortDesc)
                .append("facilities", facilities)
                .append("salesOrganisation", salesOrganisation)
                .append("distributionChannel", distributionChannel)
                .append("priceList", priceList)
                .append("hfssFlag", hfssFlag)
                .append("hfssDate", hfssDate)
                .append("operatorId", operatorId)
                .append("cHType", clothingAndHomeType)
                .append("foodType", foodType)
                .append("locationType", locationType)
                .append("stockMaintainInd", stockMaintainInd)
                .toString();
    }

    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    public static class Email {

        @JsonProperty
        private String emailAddress;

        @JsonProperty
        private LocationEnums.ContactLocationType emailType;

        public String getEmailAddress() {
            return emailAddress;
        }

        public void setEmailAddress(final String emailAddress) {
            this.emailAddress = emailAddress;
        }

        public LocationEnums.ContactLocationType getEmailType() {
            return emailType;
        }

        public void setEmailType(final LocationEnums.ContactLocationType emailType) {
            this.emailType = emailType;
        }

        @Override
        public String toString() {
            return "Email{"
                    + "emailAddress='" + emailAddress
                    + '\'' + ", emailType=" + emailType
                    + '}';
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }

            if (o == null || getClass() != o.getClass()) {
                return false;
            }

            final Email email = (Email) o;

            return new EqualsBuilder()
                    .append(emailAddress, email.emailAddress)
                    .append(emailType, email.emailType)
                    .isEquals();
        }
    }
}
