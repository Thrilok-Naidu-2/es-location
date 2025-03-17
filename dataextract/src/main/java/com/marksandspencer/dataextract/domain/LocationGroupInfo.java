package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.dataextract.domain.group.enums.ParentGroupID;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.serde.annotation.Serdeable;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@JsonPropertyOrder({"locations", "groupRelationships"})
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class LocationGroupInfo {

    private List<LocationGroup> locations;

    private List<LocationGroupMaster> groupRelationships;

    @Data
    public static class LocationGroup {

        private String id;

        private List<GroupId> groups;

    }

    @Data
    public static class GroupId {

        private String groupId;

        private ParentGroupID parentGroupId;

    }

    @Data
    public static class LocationGroupMaster {

        @Id
        @Getter(AccessLevel.NONE)
        @Setter(AccessLevel.NONE)
        private ParentGroupID parentGroup;

        @Getter(AccessLevel.NONE)
        @Setter(AccessLevel.NONE)
        private String name;

        private List<Group> groups;

        public ParentGroupID getParentGroup() {
            return parentGroup;
        }

        public void setParentGroup(ParentGroupID parentGroup) {
            this.parentGroup = parentGroup;
        }

        public String getName() {
            return parentGroup != null ? parentGroup.getParentGroupName() : name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    @Data
    @JsonPropertyOrder({"id", "name"})
    public static class Group {

        @JsonProperty("id")
        private String groupId;

        private String name;

    }
}