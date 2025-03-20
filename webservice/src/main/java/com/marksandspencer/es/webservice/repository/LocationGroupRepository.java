package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.LocationGroup;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

@MongoRepository
public interface LocationGroupRepository extends PageableRepository<LocationGroup, String> {
    LocationGroup findByLocationGroupId(String locationGroupId);
}
