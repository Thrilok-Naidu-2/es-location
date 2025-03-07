package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.Location;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

@MongoRepository
public interface LocationRepository extends PageableRepository<Location, String> {
}
