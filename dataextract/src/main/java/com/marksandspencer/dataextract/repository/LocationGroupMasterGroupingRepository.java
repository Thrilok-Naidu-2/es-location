package com.marksandspencer.dataextract.repository;


import com.marksandspencer.dataextract.domain.LocationGroupInfo;

public interface LocationGroupMasterGroupingRepository {

    LocationGroupInfo findGroupRelationShipsByParentGroupId();

}
