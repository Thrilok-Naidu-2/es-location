package com.marksandspencer.dataextract.domain.location.times;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class OperationalTimesSchedule {

    //lastUpdated is not needed to be sent to the client atm
    @JsonIgnore
    private Instant lastUpdated;

    private WeeklySchedule base;

    private List<WeeklyScheduleExceptionLocationTimes> exceptions;

}
