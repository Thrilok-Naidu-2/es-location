package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class StockMaintainIndicator {

    private String nodeId;

    private Boolean indicator;

}
