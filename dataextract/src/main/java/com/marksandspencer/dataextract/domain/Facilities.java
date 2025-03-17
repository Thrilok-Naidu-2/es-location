package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "bakery",
        "deli",
        "patisserie",
        "coffeeShop",
        "newSellingChannel",
        "customerOrdering",
        "hotFoodSeating",
        "tillPointSales",
        "foods",
        "cH"
        })
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Facilities {

    @JsonProperty
    private Boolean bakery;

    @JsonProperty
    private Boolean deli;

    @JsonProperty
    private Boolean patisserie;

    @JsonProperty
    private Boolean coffeeShop;

    @JsonProperty
    private Boolean newSellingChannel;

    @JsonProperty
    private Boolean customerOrdering;

    @JsonProperty
    private Boolean hotFoodSeating;

    @JsonProperty
    private Boolean tillPointSales;

    @JsonProperty
    private Boolean foods;

    @JsonProperty("cH")
    private Boolean clothingAndHome;

}