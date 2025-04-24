package com.marksandspencer.es.webservice.domain.location.times;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.time.LocalTime;

@Introspected
@Serdeable
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ScheduleTimes {

    @JsonProperty
    @JsonFormat(pattern = "HH:mm")
    @Schema(description = "The time the store open/start of trading. ")
    @JsonInclude
    private LocalTime start;

    @JsonProperty
    @JsonFormat(pattern = "HH:mm")
    @Schema(description = "The time the store closes/end of trading")
    @JsonInclude
    private LocalTime end;

}
