package com.marksandspencer.es.webservice.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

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
@Serdeable
@Data
public class Facilities {

    @JsonProperty
    @Schema(description = "If true then the location has a bakery. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF01")
    private Boolean bakery;

    @JsonProperty
    @Schema(description = "If true then the location has a Deli. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF02")
    private Boolean deli;

    @JsonProperty
    @Schema(description = "If true then the location has a Patisserie. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF03")
    private Boolean patisserie;

    @JsonProperty
    @Schema(description = "If true then the location has a Coffee Shop. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF04")
    private Boolean coffeeShop;

    @JsonProperty
    @Schema(description = "If true then the location has a Coffee Shop. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF05")
    private Boolean newSellingChannel;

    @JsonProperty
    @Schema(description = "If true then the location has a Customer Ordering. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF06")
    private Boolean customerOrdering;

    @JsonProperty
    @Schema(description = "If true then the location has a Hot Food Seating. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF07")
    private Boolean hotFoodSeating;

    @JsonProperty
    @Schema(description = "If true then the location has a Till Point Scales. Mapped if any site/ArticleGroup object in I0005 contains DeptNo = ZF08")
    private Boolean tillPointSales;

    @JsonProperty
    @Schema(description = "Defines if the site processes or sells foods. Mapped from I005/site/customer if one of the customer segments has DeptNo=ZSIT and Role=Z2 set to Y. True = processes/sells foods")
    private Boolean foods;

    @JsonProperty
    @Setter(AccessLevel.NONE)
    @Getter(AccessLevel.NONE)
    @Schema(description = "Defines if the site processes or sells clothing  and Home goods, If i0005/site//LocationTypeId = 0001, 0003, 0005, 0006, 0007, 0008, 0009, 0010, 0011, 0012, 0013, 0014, 0015, 0016, 0017, 0020 then true. True = processes/sells Clothing & Home")
    private Boolean cH;

    public Boolean getcH() {
        return cH;
    }

    public void setcH(Boolean cH) {
        this.cH = cH;
    }
}