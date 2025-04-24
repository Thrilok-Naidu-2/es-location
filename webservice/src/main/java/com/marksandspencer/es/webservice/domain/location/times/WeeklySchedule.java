package com.marksandspencer.es.webservice.domain.location.times;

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
        "sunday",
        "monday",
        "tuesday",
        "wednesday",
        "thursday",
        "friday",
        "saturday"
        })
@Introspected
@Serdeable
@AllArgsConstructor
@NoArgsConstructor
@Data
public class WeeklySchedule {

    @JsonProperty
    private ScheduleTimes sunday;

    @JsonProperty
    private ScheduleTimes monday;

    @JsonProperty
    private ScheduleTimes tuesday;

    @JsonProperty
    private ScheduleTimes wednesday;

    @JsonProperty
    private ScheduleTimes thursday;

    @JsonProperty
    private ScheduleTimes friday;

    @JsonProperty
    private ScheduleTimes saturday;

}
