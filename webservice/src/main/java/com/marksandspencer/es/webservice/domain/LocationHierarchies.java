package com.marksandspencer.es.webservice.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * Part of the Location object.
 */
@Data
public class LocationHierarchies {

    @JsonProperty
    private LocationHierarchy locationHierarchy;

}
