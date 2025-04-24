package com.marksandspencer.es.webservice.domain;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.marksandspencer.es.webservice.domain.group.enums.ParentGroupID;
import com.marksandspencer.es.webservice.domain.group.enums.ParentGroupName;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.bson.BsonType;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.codecs.pojo.annotations.BsonRepresentation;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"locationGroupId", "parentGroups"})
@Introspected
@Serdeable
@Data
@MappedEntity(value = "#{ T(com.marksandspencer.es.webservice.configuration.ApplicationConfig).getLocationGroupCollection()}")
public class LocationGroup {

    @Id
    @BsonProperty("_id")  // subject to correction - need to check how it saves the primary key in db, with _id or ID (should be _id in DB and ID in reponse)
    @JsonProperty("ID")
    @BsonRepresentation(BsonType.STRING)
    @Schema(description = "GLN of the associated locations. The value in the SAP interfaces in 4 digit SAP codes, which need converting to GLN. Sap Site code is from I0006/E1OCLFM/OBJEK")
    private String locationGroupId;

    @JsonProperty
    @Schema(description = "Retrieve only groups, where the parentGroup is  ZFIDIV, ZGMDIV, ZGMARE, ZGMSOC, ZFDPE, ZGMCCL, ZFDCS, ZFDMG, ZFDDRS")
    private List<ParentGroup> parentGroups;
    
    
    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    @Data
    public static class ParentGroup {

        @JsonProperty
        @Schema(description = "Mapped from I0006/E1OCLFM/E1KSSKM/Z1MD_E1KSSKM001/KLAGR   Defines the link to any site groups. Map only following groups ZFIDIV to type Finance Division, ZGMDIV to Division, "
                + "ZGMARE to Area, ZGMSOC to shape of chain, ZFDPE to promotion ends, ZGMCCL to store class. ZFDCS to Foods Shape of Chain, ZFDMG to minimum sales price, ZFDDRS to DRS Scheme")
        private ParentGroupID parentGroupId;

        @JsonProperty
        @Schema(description = "Name of above group, by converting the ID into the enumerated list")
        private ParentGroupName name;

        @JsonProperty
        @Schema(description = "List of groups attached to the store group. Normally the location will have one, but could be more")
        private List<Group> groups;
        
    }

    @Introspected
    @Serdeable.Serializable
    @Serdeable.Deserializable
    @Data
    public static class Group {

        @JsonProperty
        @Schema(description = "Defines the group node ID. Mapped from I0006/E1OCLFM/E1KSSKM/CLASS")
        private String groupId;

        @JsonProperty
        @Schema(description = "I0006/E1KLAHM/E1SWORM/KSCHL ,Where I0006/E1KLAHM/E1SWORM/SPRAS_ISO = \"EN\" and I0006/E1KLAHM/E1SWORM/KLPOS> = \"01\"")
        private String name;
        
    }
}
