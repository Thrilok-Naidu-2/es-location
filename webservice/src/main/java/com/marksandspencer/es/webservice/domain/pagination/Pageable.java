package com.marksandspencer.es.webservice.domain.pagination;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "pageNumber",
        "pageSize",
        "sort",
        "offset",
        "paged",
        "unpaged"
})
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class Pageable {

    private Integer pageNumber;

    private Integer pageSize;

    private Sort sort;

    private Long offset;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean paged;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean unpaged;


    public boolean isUnpaged() {
        return unpaged;
    }

    public void setUnpaged(boolean unpaged) {
        this.unpaged = unpaged;
    }

    public boolean isPaged() {
        return paged;
    }

    public void setPaged(boolean paged) {
        this.paged = paged;
    }

}
