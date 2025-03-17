package com.marksandspencer.dataextract.domain.location.times;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@MappedEntity(value = "LocationTimes_v2")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class LocationTimes {

    @Id
    private String locationId;

    @JsonInclude
    @Setter(AccessLevel.NONE)
    private OperationalTimesSchedule tradingHours;

    public LocationTimes(final String locationId, final OperationalTimesSchedule tradingHours) {
        this.locationId = locationId;
        setTradingHours(tradingHours);
    }

    public void setTradingHours(final OperationalTimesSchedule tradingHours) {
        this.tradingHours = isAnyTimeSet(tradingHours) ? tradingHours : new OperationalTimesSchedule();
    }

    private static boolean isAnyTimeSet(final OperationalTimesSchedule tradingHours) {
        return tradingHours != null && (tradingHours.getBase() != null || tradingHours.getExceptions() != null);
    }

}
