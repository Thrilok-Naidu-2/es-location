package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.CrudRepository;

@MongoRepository
public interface LocationTimesRepository extends CrudRepository<LocationTimes, String> {
}
