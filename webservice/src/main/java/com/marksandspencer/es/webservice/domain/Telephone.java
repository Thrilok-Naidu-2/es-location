package com.marksandspencer.es.webservice.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "phoneNumber",
        "phoneType"
        })
@Introspected
@Serdeable
@Data
public class Telephone {
    @JsonProperty
    @Schema(description = "Mapping I005/Site/Contacts/TelephoneNo")
    private String phoneNumber;

    @JsonProperty
    @Schema(description = "Type of phone,office, home")
    private String phoneType;

}
