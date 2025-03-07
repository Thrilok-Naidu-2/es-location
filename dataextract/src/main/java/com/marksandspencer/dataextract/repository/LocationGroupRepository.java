package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.LocationGroup;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

@MongoRepository
public interface LocationGroupRepository extends PageableRepository<LocationGroup, String> {
}
