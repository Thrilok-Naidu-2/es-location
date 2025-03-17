package com.marksandspencer.dataextract.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.marksandspencer.dataextract.domain.group.enums.ParentGroupID;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;
import org.bson.codecs.pojo.annotations.BsonProperty;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@MappedEntity(value = "LocationGroup")
@Introspected
@Serdeable.Serializable
@Serdeable.Deserializable
public class LocationGroupMaster {

    @JsonProperty
    @Id
    @BsonProperty("_id")
    private String locationGroupId;

    @JsonProperty
    private String messageId;

    @JsonProperty
    private ParentGroupID parentGroupId;

    @JsonProperty
    private String groupName;

}
