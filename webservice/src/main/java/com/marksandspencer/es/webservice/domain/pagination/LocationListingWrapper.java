package com.marksandspencer.es.webservice.domain.pagination;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.es.webservice.domain.LocationListing;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "content",
        "pageable",
        "last",
        "totalElements",
        "totalPages",
        "first",
        "size",
        "number",
        "sort",
        "numberOfElements",
        "empty"
})
public class LocationListingWrapper {

    private List<LocationListing> content;

    private Pageable pageable;

    private boolean last;

    private long totalElements;

    private int totalPages;

    private boolean first;

    private int size;

    private int number;

    private Sort sort;

    private int numberOfElements;

    private boolean empty;

    public LocationListingWrapper(PaginationWrapper<LocationListing> paginationWrapper) {
        this.content = paginationWrapper.getContent();
        this.pageable = paginationWrapper.getPageable();
        this.last = paginationWrapper.isLast();
        this.totalElements = paginationWrapper.getTotalElements();
        this.totalPages = paginationWrapper.getTotalPages();
        this.first = paginationWrapper.isFirst();
        this.size = paginationWrapper.getSize();
        this.number = paginationWrapper.getNumber();
        this.sort = paginationWrapper.getSort();
        this.numberOfElements = paginationWrapper.getNumberOfElements();
        this.empty = paginationWrapper.isEmpty();
    }
}
