package com.marksandspencer.es.webservice.domain.wrappers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Introspected
@Serdeable
@Data
public class StockMaintainIndicator {

    private String nodeId;

    private Boolean indicator;
    
}
