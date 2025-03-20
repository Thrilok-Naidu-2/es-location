package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.exception.InvalidParameterException;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;

import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import static org.apache.commons.lang3.StringUtils.isNotEmpty;

public class LocationSearchRepositoryImpl implements LocationSearchRepository {

    //private final MongoTemplate mongoTemplate;

    private static final String LOCATION_FIELD_ID = "_id";

    private static final String LOCATION_FIELD_LOCATION_NAME = "locationName";

    private static final String LOCATION_FIELD_SALES_ORGANISATION = "salesOrganisation";

//    @Autowired
//    public LocationSearchRepositoryImpl(final MongoTemplate mongoTemplate) {
//        this.mongoTemplate = mongoTemplate;
//    }

    //@Override
    public Page<Location> findByParamsMatchRegex(String locationId, String locationName, String salesOrganisation, Pageable pageable) {
//        Criteria criteria = new Criteria();
//
//        if (isNotEmpty(locationId)) {
//            validateRegex("locationId", locationId);
//            criteria = criteria.and(LOCATION_FIELD_ID).regex(locationId);
//        }
//
//        if (isNotEmpty(locationName)) {
//            validateRegex("locationName", locationName);
//            criteria = criteria.and(LOCATION_FIELD_LOCATION_NAME).regex(locationName, "i");
//        }
//
//        if (isNotEmpty(salesOrganisation)) {
//            validateRegex("salesOrganisation", salesOrganisation);
//            criteria = criteria.and(LOCATION_FIELD_SALES_ORGANISATION).regex(salesOrganisation);
//        }
//
//
//        Query query = new Query().addCriteria(criteria).with(pageable);
//
//        List<Location> locations = mongoTemplate.find(query, Location.class);
//
//        long total = mongoTemplate.count(query.skip(-1).limit(-1), Location.class);
//
        Page<Location> page = null; /*= new Pageable<Location>(locations, pageable, total);*/
//
        return page;
    }

    private void validateRegex(String field, String regex) {
        try {
            Pattern.compile(regex);
        } catch (PatternSyntaxException ex) {
            throw new InvalidParameterException("Invalid value for parameter: " + field);
        }
    }
}