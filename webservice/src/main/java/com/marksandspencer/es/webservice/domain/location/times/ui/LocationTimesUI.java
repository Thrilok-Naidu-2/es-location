package com.marksandspencer.es.webservice.domain.location.times.ui;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

import java.util.List;

@JsonPropertyOrder({
        "locationId",
        "sapSiteCode",
        "locationName",
        "facilities",
        "services",
        "hourTypes"
        })
@Introspected
@Serdeable
@NoArgsConstructor
@Data
@MappedEntity(value = "#{ T(com.marksandspencer.es.webservice.configuration.ApplicationConfig).getLocationTimesUiCollection()}")
public class LocationTimesUI {

    @JsonProperty
    @Id
    @Schema(description = "A physical location that has the ability to hold stock. 13 digits to cover to Global Location Numbers. Mapping concatenation of I005/Site/IntlLocNo1, IntlLocNo2, IntLocNoInd")
    private String locationId;

    @JsonProperty
    @Schema(description = "Legacy site ID from SAP for applications not able to build GLN. Mapping of I005/Site/Site")
    private String sapSiteCode;

    @JsonProperty
    @Schema(description = "Recognised name of Location. Mapping I005/Site/Contacts/SupplierName")
    private String locationName;

    @JsonProperty
    private List<FacilitiesUI> facilities;

    @JsonProperty
    private List<Service> services;

    @JsonProperty
    private List<HourTypes> hourTypes;

    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private boolean isBank;

    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private boolean isStore;


    public LocationTimesUI(final String locationId, final String sapSiteCode, final String locationName, final List<FacilitiesUI> facilities, final List<Service> services, final List<HourTypes> hourTypes) {
        this.locationId = locationId;
        this.sapSiteCode = sapSiteCode;
        this.locationName = locationName;
        this.facilities = facilities;
        this.services = services;
        this.hourTypes = hourTypes;
    }

    public boolean isBank() {
        return isBank;
    }

    public void setBank(boolean bank) {
        isBank = bank;
    }

    public boolean isStore() {
        return isStore;
    }

    public void setStore(boolean store) {
        isStore = store;
    }

}
