package com.marksandspencer.es.webservice.domain.location.times;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "base",
        "exceptions"
        })
@Introspected
@Serdeable
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OperationalTimesSchedule {

    @JsonProperty
    @Schema(description = "Base times for the trading hour object")
    private WeeklySchedule base;

    @JsonProperty
    @Schema(description = "Exception times - based on I0005/Site/TradingHoursException")
    private List<WeeklyScheduleExceptionLocationTime> exceptions;

}
