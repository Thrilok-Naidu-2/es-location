package com.marksandspencer.dataextract.domain.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Setter;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Serdeable
public class ErrorResponse implements DataExtractResponse {

    @JsonProperty
    @Setter(AccessLevel.NONE)
    private final String message;

    public ErrorResponse(final String message) {
        this.message = message;
    }

}
