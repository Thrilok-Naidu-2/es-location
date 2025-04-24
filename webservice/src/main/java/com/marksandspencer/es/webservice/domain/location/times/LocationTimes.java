package com.marksandspencer.es.webservice.domain.location.times;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

@JsonPropertyOrder({
        "locationId",
        "tradingHours"
        })
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
@NoArgsConstructor
@Data
@MappedEntity(value = "#{ T(com.marksandspencer.es.webservice.configuration.ApplicationConfig).getLocationTimesCollection()}")
public class LocationTimes {

    @JsonProperty
    @Id
    @Schema(description = "A physical location that has the ability to hold stock. 13 digits to cover to Global Location Numbers. Mapping concatenation of I005/Site/IntlLocNo1, IntlLocNo2, IntLocNoInd)")
    private String locationId;

    @JsonProperty
    @Schema(description = "Based on I0005/Site/GoodsReceipt. Tech debt in version 2.0 and to be removed when subscribers agree")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @Setter(AccessLevel.NONE)
    private OperationalTimesSchedule tradingHours;

    public LocationTimes(final String locationId, final OperationalTimesSchedule tradingHours) {
        this.locationId = locationId;
        setTradingHours(tradingHours);
    }

    public void setTradingHours(final OperationalTimesSchedule tradingHours) {
        this.tradingHours = isAnyTimeSet(tradingHours) ? tradingHours : null;
    }

    private static boolean isAnyTimeSet(final OperationalTimesSchedule tradingHours) {
        return tradingHours != null && (tradingHours.getBase() != null || tradingHours.getExceptions() != null);
    }

}
