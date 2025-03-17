package com.marksandspencer.dataextract.domain.location.times;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class WeeklyScheduleExceptionLocationTimes {

    private LocalDate validFrom;

    private LocalDate validTo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Setter(AccessLevel.NONE)
    private WeeklyScheduleForExceptionLocationTimes exception;

    public WeeklyScheduleExceptionLocationTimes(final LocalDate validFrom, final LocalDate validTo, final WeeklyScheduleForExceptionLocationTimes exception) {
        this.validFrom = validFrom;
        this.validTo = validTo;
        setException(exception);
    }

    public void setException(final WeeklyScheduleForExceptionLocationTimes exception) {
        this.exception = isAnyDaySet(exception) ? exception : null;
    }

    private static boolean isAnyDaySet(final WeeklyScheduleForExceptionLocationTimes exception) {
        return exception != null && (exception.getSunday() != null || exception.getMonday() != null || exception.getTuesday() != null || exception.getWednesday() != null || exception.getThursday() != null || exception.getFriday() != null || exception.getSaturday() != null);
    }

}
