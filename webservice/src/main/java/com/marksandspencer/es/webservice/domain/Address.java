package com.marksandspencer.es.webservice.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

/**
 * Part of the Location object.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "city",
        "postcode",
        "country",
        "addressLine"
        })
@Introspected
@Serdeable
@Data
public class Address {

    @JsonProperty
    @Schema(description = "Mapping I005/Site/Contacts/PostalAddress/City")
    private String city;

    @JsonProperty
    @Schema(description = "Mapping I005/Site/Contacts/CompanyPostalCode")
    private String postcode;

    @JsonProperty
    @Schema(description = "Definition of country where characteristics apply ISO 2 digit. Mapping I005/Site/Contacts/PostalAddress/CtryCode")
    private String country;

    @JsonProperty
    @Schema(description = "House name, number and road. Mapping I005/Site/Contacts/PostalAddress/Street")
    private String addressLine;
    
}