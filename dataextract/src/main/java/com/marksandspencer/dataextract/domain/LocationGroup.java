package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.dataextract.domain.group.enums.ParentGroupID;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"locationGroupId", "parentGroups"})
@MappedEntity(value = "GlnLocationGroups")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class LocationGroup {

    @Id
    private String locationId;

    @JsonProperty
    private List<ParentGroup> parentGroups;

    @Data
    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    public static class ParentGroup {

        @JsonProperty
        private ParentGroupID parentGroupId;

        @JsonProperty
        private String name;

        @JsonProperty
        private List<Group> groups;

    }

    @Data
    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    public static class Group {

        @JsonProperty
        private String groupId;

        @JsonProperty
        private String name;

    }
}