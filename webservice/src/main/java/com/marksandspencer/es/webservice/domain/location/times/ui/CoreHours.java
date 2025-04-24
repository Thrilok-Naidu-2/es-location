package com.marksandspencer.es.webservice.domain.location.times.ui;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonPropertyOrder({
        "day",
        "open",
        "close"
        })
@Introspected
@Serdeable
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CoreHours {

    @JsonProperty
    private String day;

    @JsonProperty
    private String open;

    @JsonProperty
    private String close;

}
