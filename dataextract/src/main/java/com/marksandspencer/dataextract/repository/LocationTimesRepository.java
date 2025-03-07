package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.location.times.LocationTimes;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

@MongoRepository
public interface LocationTimesRepository extends PageableRepository<LocationTimes, String> {
}
