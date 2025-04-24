package com.marksandspencer.es.webservice.domain.location.times.ui;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;


@JsonPropertyOrder({
        "name",
        "description",
        "state",
        "date",
        "openTime",
        "closeTime"
        })
@Introspected
@Serdeable
@NoArgsConstructor
@AllArgsConstructor
@Data
public class SpecialHours {

    @JsonProperty
    private String name;

    @JsonProperty
    private String description;

    @JsonProperty
    private String state;

    @JsonProperty
    private String date;

    @JsonProperty
    private String openTime;

    @JsonProperty
    private String closeTime;

}
