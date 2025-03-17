package com.marksandspencer.dataextract.domain.location.times;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class WeeklySchedule {

    private ScheduleTimes sunday;

    private ScheduleTimes monday;

    private ScheduleTimes tuesday;

    private ScheduleTimes wednesday;

    private ScheduleTimes thursday;

    private ScheduleTimes friday;

    private ScheduleTimes saturday;
}
