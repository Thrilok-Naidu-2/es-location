package com.marksandspencer.es.webservice.domain.location.times;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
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
@Serdeable.Serializable
@Serdeable.Deserializable
public class WeeklyScheduleExceptionLocationTime {

    @JsonProperty
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validFrom;

    @JsonProperty
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate validTo;

    //original
//    @JsonProperty
//    //@JsonInclude(JsonInclude.Include.NON_NULL)
//    @JsonInclude
//    private WeeklyScheduleForExceptionLocationTime exception;

    @JsonProperty
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    private WeeklySchedule exception;

    public WeeklyScheduleExceptionLocationTime() {
    }

    public WeeklyScheduleExceptionLocationTime(final LocalDate validFrom, final LocalDate validTo, final WeeklyScheduleForExceptionLocationTime exception) {
        this.validFrom = validFrom;
        this.validTo = validTo;
        setException(exception);
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(final LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(final LocalDate validTo) {
        this.validTo = validTo;
    }


    //original
    public WeeklySchedule getException() {
        return exception;
    }

//    public WeeklyScheduleForExceptionLocationTime getException() {
//        return exception; //subject to correction
//    }

    //original
//    public void setException(final WeeklyScheduleForExceptionLocationTime exception) {
//        this.exception = isAnyDaySet(exception) ? exception : null;
//    }

    public void setException(final WeeklySchedule exception) {
        this.exception = isAnyDaySet(exception) ? exception : null;
    }

    //original
//    private static boolean isAnyDaySet(final WeeklyScheduleForExceptionLocationTime exception) {
//        return exception != null && (exception.getSunday() != null || exception.getMonday() != null || exception.getTuesday() != null || exception.getWednesday() != null || exception.getThursday() != null || exception.getFriday() != null || exception.getSaturday() != null);
//    }

    private static boolean isAnyDaySet(final WeeklySchedule exception) {
        return exception != null && (exception.getSunday() != null || exception.getMonday() != null || exception.getTuesday() != null || exception.getWednesday() != null || exception.getThursday() != null || exception.getFriday() != null || exception.getSaturday() != null);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        final WeeklyScheduleExceptionLocationTime that = (WeeklyScheduleExceptionLocationTime) o;

        return new EqualsBuilder()
                .append(validFrom, that.validFrom)
                .append(validTo, that.validTo)
                .append(exception, that.exception)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(validFrom)
                .append(validTo)
                .append(exception)
                .toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("validFrom", validFrom)
                .append("validTo", validTo)
                .append("exception", exception)
                .toString();
    }
}
