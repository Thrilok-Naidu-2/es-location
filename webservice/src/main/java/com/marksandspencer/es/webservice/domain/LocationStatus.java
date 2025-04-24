package com.marksandspencer.es.webservice.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import java.time.Instant;

/**
 * Part of the Location object.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "blockingReason",
        "blockFromDate",
        "blockToDate"
        })
@Introspected
@Serdeable
@Data
public class LocationStatus {

    @JsonProperty
    @Schema(description = "Mapping I005/Site/Layout/BlockingReason map to enum list")
    private String blockingReason;

    @JsonProperty
    @Schema(description = "Just a date. Values only valid when the Location Status is Temporary Closure. Mapping I005/Site/Layout/BlockFromDate")
    private Instant blockFromDate;

    @JsonProperty
    @Schema(description = "Just a date. Values only valid when the Location Status is Temporary Closure. Mapping I005/Site/Layout/BlockToDate")
    private Instant blockToDate;

}