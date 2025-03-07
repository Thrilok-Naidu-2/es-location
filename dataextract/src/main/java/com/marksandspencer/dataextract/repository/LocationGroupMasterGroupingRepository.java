package com.marksandspencer.dataextract.repository;


import com.marksandspencer.dataextract.domain.LocationGroupInfo;
import io.micronaut.data.annotation.Repository;
import io.micronaut.data.mongodb.annotation.MongoRepository;


//**@Repository
public interface LocationGroupMasterGroupingRepository {

    LocationGroupInfo findGroupRelationShipsByParentGroupId();

}
