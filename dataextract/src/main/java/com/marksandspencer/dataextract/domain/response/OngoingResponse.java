package com.marksandspencer.dataextract.domain.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.dataextract.domain.status.ExtractStatus;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "status",
        "resourceUrl",
        "started",
        "expected"})
@Serdeable
public class OngoingResponse implements DataExtractResponse {

    @JsonProperty
    private final ExtractStatus status;

    @JsonProperty
    private final String resourceUrl;

    @JsonProperty
    private final Instant started;

    @JsonProperty
    private final Instant expected;

}
