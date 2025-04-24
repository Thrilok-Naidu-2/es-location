package com.marksandspencer.es.webservice.domain.location.times.ui;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "hourTypeId",
        "hourTypeName",
        "coreHours",
        "specialHours"
        })
@Introspected
@Serdeable
@NoArgsConstructor
@AllArgsConstructor
@Data
public class HourTypes {

    @JsonProperty
    private String hourTypeId;

    @JsonProperty
    private String hourTypeName;

    @JsonProperty
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<CoreHours> coreHours;

    @JsonProperty
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<SpecialHours> specialHours;

}
