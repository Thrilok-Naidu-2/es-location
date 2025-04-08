package com.marksandspencer.es.webservice.configuration;

import com.marksandspencer.es.webservice.domain.pagination.Pageable;
import com.marksandspencer.es.webservice.domain.pagination.PaginationWrapper;
import com.marksandspencer.es.webservice.domain.pagination.Sort;
import io.micronaut.data.model.Page;
import jakarta.inject.Singleton;

@Singleton
public class SpringPaginationMapper {

    public <T> PaginationWrapper<T> pagingResponseConverter(Page<T> pageResponse) {

        Sort sort = new Sort();
        sort.setSorted(pageResponse.getSort().isSorted());
        sort.setEmpty(!pageResponse.getSort().isSorted());
        sort.setUnsorted(!pageResponse.getSort().isSorted());

        Pageable pageable =  new Pageable();
        pageable.setOffset(pageResponse.getOffset());
        pageable.setPageNumber(pageResponse.getPageNumber());
        pageable.setPageSize(pageResponse.getSize());
        pageable.setPaged(!pageResponse.getPageable().isUnpaged());
        pageable.setUnpaged(pageResponse.getPageable().isUnpaged());
        pageable.setSort(sort);

        PaginationWrapper<T> response = new PaginationWrapper<>();
        response.setContent(pageResponse.getContent());
        response.setPageable(pageable);
        response.setLast(!pageResponse.hasNext());
        response.setTotalPages(pageResponse.getTotalPages());
        response.setTotalElements(pageResponse.getTotalSize());
        response.setSize(pageResponse.getSize());
        response.setSort(sort);
        response.setNumber(pageResponse.getPageNumber());
        response.setFirst(!pageResponse.hasPrevious());
        response.setNumberOfElements(pageResponse.getNumberOfElements());
        response.setEmpty(pageResponse.isEmpty());

        return response;
    }
}

