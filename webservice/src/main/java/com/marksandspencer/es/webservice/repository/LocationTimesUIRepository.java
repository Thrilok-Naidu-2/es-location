package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.CrudRepository;

@MongoRepository
public interface LocationTimesUIRepository extends CrudRepository<LocationTimesUI, String> {

    LocationTimesUI findBySapSiteCode(String sapSiteCode);

    void deleteByLocationId(String locationId); //subject to correction - added for integration test
}
