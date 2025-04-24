package com.marksandspencer.es.webservice.domain.location.times;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.bson.codecs.pojo.annotations.BsonProperty;

import java.time.LocalDate;

@JsonPropertyOrder({
        "validFrom",
        "validTo",
        "exception"
        })
@Introspected
@Serdeable
@Data
@NoArgsConstructor
public class WeeklyScheduleExceptionLocationTime {

    @JsonProperty
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @JsonProperty
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    @JsonProperty
    @Setter(AccessLevel.NONE)
    private WeeklySchedule exception;

    public WeeklyScheduleExceptionLocationTime(final LocalDate validFrom, final LocalDate validTo, final WeeklyScheduleForExceptionLocationTime exception) {
        this.validFrom = validFrom;
        this.validTo = validTo;
        setException(exception);
    }

    public void setException(final WeeklySchedule exception) {
        this.exception = isAnyDaySet(exception) ? exception : null;
    }

    private static boolean isAnyDaySet(final WeeklySchedule exception) {
        return exception != null && (exception.getSunday() != null || exception.getMonday() != null || exception.getTuesday() != null || exception.getWednesday() != null || exception.getThursday() != null || exception.getFriday() != null || exception.getSaturday() != null);
    }

}
