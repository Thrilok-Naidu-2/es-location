package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.LocationGroup;
import com.marksandspencer.dataextract.domain.LocationGroupInfo;
import com.marksandspencer.dataextract.domain.group.enums.ParentGroupID;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import io.micronaut.context.annotation.Value;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import jakarta.inject.Inject;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.apache.commons.collections4.CollectionUtils.isNotEmpty;

@MongoRepository
public class LocationGroupMasterRepositoryImpl implements LocationGroupMasterGroupingRepository {

    private static final Logger log = LoggerFactory.getLogger(LocationGroupMasterRepositoryImpl.class);
    private final MongoClient mongoClient;
    private final String collectionName;
    private final String databaseName;

    @Inject
    public LocationGroupMasterRepositoryImpl(MongoClient mongoClient,
                                             @Value("${micronaut.data.mongodb.locationGroupMasterCollectionName}") String collectionName,
                                             @Value("${micronaut.data.mongodb.databaseName}") String databaseName) {
        this.mongoClient = mongoClient;
        this.collectionName = collectionName;
        this.databaseName = databaseName;
    }


    public LocationGroupInfo findGroupRelationShipsByParentGroupId() {
        MongoDatabase database = mongoClient.getDatabase("dev-es-0001");

        LocationGroupInfo locationGroupInfo = new LocationGroupInfo();
        locationGroupInfo.setGroupRelationships(getGroupRelationships(database));

        List<LocationGroupInfo.LocationGroup> locations = getLocationGroups(database);
        if (!locations.isEmpty()) {
            locationGroupInfo.setLocations(locations);
        }

        return locationGroupInfo;
    }

    // Extracted method to fetch Group Relationships
    private List<LocationGroupInfo.LocationGroupMaster> getGroupRelationships(MongoDatabase database) {
        MongoCollection<Document> groupCollection = database.getCollection("LocationGroup");

        List<Document> pipeline = Arrays.asList(
                new Document("$group", new Document("_id", "$parentGroupId")
                        .append("groups", new Document("$push",
                                new Document("id", "$_id").append("name", "$groupName")
                        ))
                )
        );

        AggregateIterable<Document> groupResults = groupCollection.aggregate(pipeline);
        List<LocationGroupInfo.LocationGroupMaster> groupList = new ArrayList<>();

        for (Document doc : groupResults) {
            LocationGroupInfo.LocationGroupMaster groupMaster = new LocationGroupInfo.LocationGroupMaster();
            groupMaster.setParentGroup(ParentGroupID.valueOf(doc.getString("_id")));
            groupMaster.setGroups(mapInfoGroups(doc.getList("groups", Document.class)));
            groupList.add(groupMaster);
        }

        return groupList;
    }

    // Extracted method to fetch Location Groups
    private List<LocationGroupInfo.LocationGroup> getLocationGroups(MongoDatabase database) {
        MongoCollection<Document> locationGroupCollection = database.getCollection("GlnLocationGroups");
        log.debug("Fetching location groups...");

        List<LocationGroupInfo.LocationGroup> locations = new ArrayList<>();
        for (Document doc : locationGroupCollection.find()) {
            LocationGroup locationGroup = new LocationGroup();
            locationGroup.setLocationId(doc.getString("_id"));
            locationGroup.setParentGroups(mapParentGroups(doc.getList("parentGroups", Document.class)));
            locations.add(createLocation(locationGroup));
        }

        return locations;
    }

    // Helper method to map Parent Groups
    private List<LocationGroup.ParentGroup> mapParentGroups(List<Document> parentGroupDocs) {
        List<LocationGroup.ParentGroup> parentGroups = new ArrayList<>();
        if (parentGroupDocs != null) {
            for (Document parentDoc : parentGroupDocs) {
                LocationGroup.ParentGroup parentGroup = new LocationGroup.ParentGroup();
                String parentGroupIdString = parentDoc.getString("parentGroupId");

                if (parentGroupIdString != null) {
                    parentGroup.setParentGroupId(ParentGroupID.valueOf(parentGroupIdString));
                }
                parentGroup.setGroups(mapGroups(parentDoc.getList("groups", Document.class)));
                parentGroups.add(parentGroup);
            }
        }
        return parentGroups;
    }

    // Helper method to map Groups for LocationGroupInfo.Group
    private List<LocationGroupInfo.Group> mapInfoGroups(List<Document> groupDocs) {
        List<LocationGroupInfo.Group> groups = new ArrayList<>();
        if (groupDocs != null) {
            for (Document groupDoc : groupDocs) {
                LocationGroupInfo.Group group = new LocationGroupInfo.Group();
                group.setGroupId(groupDoc.getString("id"));
                group.setName(groupDoc.getString("name"));
                groups.add(group);
            }
        }
        return groups;
    }

    // Existing method to map Groups for LocationGroup.Group
    private List<LocationGroup.Group> mapGroups(List<Document> groupDocs) {
        List<LocationGroup.Group> groups = new ArrayList<>();
        if (groupDocs != null) {
            for (Document groupDoc : groupDocs) {
                LocationGroup.Group group = new LocationGroup.Group();
                group.setGroupId(groupDoc.getString("groupId"));
                group.setName(groupDoc.getString("name"));
                groups.add(group);
            }
        }
        return groups;
    }


    private LocationGroupInfo.LocationGroup createLocation(final LocationGroup location) {
        LocationGroupInfo.LocationGroup locationGroup = new LocationGroupInfo.LocationGroup();
        locationGroup.setId(location.getLocationId());
        if (isNotEmpty(location.getParentGroups())) {
            List<LocationGroupInfo.GroupId> groupIds = new ArrayList<>();
            locationGroup.setGroups(groupIds);
            location.getParentGroups().stream()
                    .filter(parentGroup -> isNotEmpty(parentGroup.getGroups()))
                    .forEach(parentGroup -> parentGroup.getGroups()
                            .forEach(group -> groupIds.add(createGroupId(parentGroup, group))));
        }
        return locationGroup;
    }

    private LocationGroupInfo.GroupId createGroupId(final LocationGroup.ParentGroup parentGroup, final LocationGroup.Group group) {
        LocationGroupInfo.GroupId groupId = new LocationGroupInfo.GroupId();
        groupId.setGroupId(group.getGroupId());
        groupId.setParentGroupId(parentGroup.getParentGroupId());
        return groupId;
    }
}
