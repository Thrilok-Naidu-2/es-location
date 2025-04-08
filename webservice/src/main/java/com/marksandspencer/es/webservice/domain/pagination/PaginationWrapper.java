package com.marksandspencer.es.webservice.domain.pagination;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "content",
        "Pageable",
        "last",
        "totalPages",
        "totalElements",
        "size",
        "sort",
        "number",
        "first",
        "numberOfElements",
        "empty"
})

@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class PaginationWrapper<T> {

    private List<T> content;

    private Pageable pageable;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean last;

    private Integer totalPages;

    private Long totalElements;

    private Integer size;

    private Sort sort;

    private Integer number;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean first;

    @Getter
    private Integer numberOfElements;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private boolean empty;

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }


    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }


    public boolean isEmpty() {
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }
}