package com.marksandspencer.es.webservice.repository;


import com.marksandspencer.es.webservice.domain.Location;
import com.marksandspencer.es.webservice.domain.LocationEnums;
import com.marksandspencer.es.webservice.exception.InvalidParameterException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import jakarta.inject.Singleton;
import org.bson.Document;
import org.bson.conversions.Bson;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import static org.apache.commons.lang3.StringUtils.isNotEmpty;

@Singleton
public class LocationSearchRepositoryImpl implements LocationSearchRepository {

    private final MongoCollection<Document> collection;

    private static final String LOCATION_FIELD_ID = "_id";

    private static final String LOCATION_FIELD_LOCATION_NAME = "locationName";

    private static final String LOCATION_FIELD_SALES_ORGANISATION = "salesOrganisation";

    public LocationSearchRepositoryImpl(MongoClient mongoClient) {
        this.collection = mongoClient.getDatabase("dev-es-0001").getCollection("location-v2");
    }

    //@Override
    public Page<Location> findByParamsMatchRegex(String locationId, String locationName, String salesOrganisation, Pageable pageable) {
        List<Bson> filters = new ArrayList<>();

        if (isNotEmpty(locationId)) {
            validateRegex("locationId", locationId);
            filters.add(Filters.regex(LOCATION_FIELD_ID, locationId));
        }

        if (isNotEmpty(locationName)) {
            validateRegex("locationName", locationName);
            filters.add(Filters.regex(LOCATION_FIELD_LOCATION_NAME, locationName, "i"));
        }

        if (isNotEmpty(salesOrganisation)) {
            validateRegex("salesOrganisation", salesOrganisation);
            filters.add(Filters.regex(LOCATION_FIELD_SALES_ORGANISATION, salesOrganisation));
        }

        Bson queryFilter = filters.isEmpty() ? new Document() : Filters.and(filters);

        List<Location> locations = collection.find(queryFilter)
                .skip((int) pageable.getOffset())
                .limit(pageable.getSize())
                .map(doc -> mapToLocation(doc))
                .into(new ArrayList<>());

        long total = collection.countDocuments(queryFilter);

        return Page.of(locations, pageable, total);
    }

    private void validateRegex(String field, String regex) {
        try {
            Pattern.compile(regex);
        } catch (PatternSyntaxException ex) {
            throw new InvalidParameterException("Invalid regex for parameter: " + field);
        }
    }

    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private Location mapToLocation(Document doc) {
        Location location = new Location();
        location.setLocationId(doc.getString("_id"));
        location.setLocationName(doc.getString("locationName"));
        location.setSalesOrganisation(doc.getString("salesOrganisation"));
        location.setLocationDescription(doc.getString("locationDescription"));
        location.setLegacyShortDesc(doc.getString("legacyShortDesc"));
        location.setSapSiteCode(doc.getString("sapSiteCode"));
        location.setLocationType(LocationEnums.LocationType.valueOf(doc.getString("locationType")));
        return location;
    }

}
