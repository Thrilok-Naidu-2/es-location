package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "city",
        "postcode",
        "country",
        "addressLine"
        })
@XmlType(propOrder = {
        "city",
        "postcode",
        "country",
        "addressLine"
        })
@XmlRootElement(name = "address")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Address {

    @Id
    @JsonProperty
    private String addressId;

    @JsonProperty
    private String city;

    @JsonProperty
    private String postcode;

    @JsonProperty
    private String country;

    @JsonProperty
    private String addressLine;

}