package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.LocationGroupMaster;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.PageableRepository;

@MongoRepository
public interface LocationGroupMasterRepository extends PageableRepository<LocationGroupMaster, String> {

}
