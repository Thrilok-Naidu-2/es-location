package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "blockingReason",
        "blockFromDate",
        "blockToDate"
        })
@XmlType(propOrder = {
        "blockingReason",
        "blockFromDate",
        "blockToDate"
        })
@XmlRootElement(name = "locationStatus")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class LocationStatus {

    @JsonProperty
    private String blockingReason;

    @JsonProperty
    private LocalDate blockFromDate;

    @JsonProperty
    private LocalDate blockToDate;

}