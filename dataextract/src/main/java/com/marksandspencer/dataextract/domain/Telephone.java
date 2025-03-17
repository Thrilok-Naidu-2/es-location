package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "phoneNumber",
        "phoneType"
        })
@XmlType(propOrder = {
        "phoneNumber",
        "phoneType"
        })
@XmlRootElement(name = "telephone")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Telephone {

    @JsonProperty
    private String phoneNumber;

    @JsonProperty
    private String phoneType;

}