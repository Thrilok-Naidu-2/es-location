package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.Location;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import io.micronaut.data.mongodb.annotation.MongoFilter;

public interface LocationSearchRepository {

    Page<Location> findByParamsMatchRegex(String locationId, String locationName, String salesOrganisation, Pageable pageable);
}
