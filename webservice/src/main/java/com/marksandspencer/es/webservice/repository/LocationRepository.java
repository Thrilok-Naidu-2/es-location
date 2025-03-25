package com.marksandspencer.es.webservice.repository;



import com.marksandspencer.es.webservice.domain.Location;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

import java.util.List;

@MongoRepository
public interface LocationRepository extends PageableRepository<Location, String> /*, LocationSearchRepository*/ {

    Location findByLocationId(String locationId);

    Location findBySapSiteCode(String sapSiteCode);

    List<Location> findBySapSiteCodeIn(List<String> locationId);

    List<Location> findByLocationIdIn(List<String> locationId);

}
