package com.marksandspencer.dataextract.domain.status;

import io.micronaut.core.annotation.Generated;
import io.micronaut.core.annotation.Indexed;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.*;
import io.micronaut.serde.annotation.Serdeable;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.bson.types.ObjectId;

import java.time.Instant;

@Introspected
@Serdeable
//@MappedEntity(value = "#{ T(com.marksandspencer.dataextract.configuration.ApplicationConfig).getDataExtractStatusCollectionName()}")
//@MappedEntity(value = "DataExtractStatus-v2")
@MappedEntity(value = "StandAloneDataExtractStatus")
public class DataExtractStatus {

    public DataExtractStatus(final String extractName, final Instant extractTime, final ExtractStatus extractStatus) {
        this.extractName = extractName;
        this.extractTime = extractTime;
        this.extractStatus = extractStatus;
    }

    @Id
//    @GeneratedValue
//    @MappedProperty(value = "_id")
    private ObjectId id;

    //    @MappedProperty(value = "extractName")
    private String extractName;

//    @MappedProperty(value = "extractTime")
    private Instant extractTime;

//    @MappedProperty(value = "extractStatus")
    private ExtractStatus extractStatus;

//    public String getId() {
//        return id;
//    }
//
//    public void setId(final String id) {
//        this.id = id;
//    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getExtractName() {
        return extractName;
    }

    public Instant getExtractTime() {
        return extractTime;
    }

    public ExtractStatus getExtractStatus() {
        return extractStatus;
    }

    public void setExtractName(final String extractName) {
        this.extractName = extractName;
    }

    public void setExtractTime(final Instant extractTime) {
        this.extractTime = extractTime;
    }

    public void setExtractStatus(final ExtractStatus extractStatus) {
        this.extractStatus = extractStatus;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        final DataExtractStatus that = (DataExtractStatus) o;

        return new EqualsBuilder()
                .append(id, that.id)
                .append(extractName, that.extractName)
                .append(extractTime, that.extractTime)
                .append(extractStatus, that.extractStatus)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37)
                .append(id)
                .append(extractName)
                .append(extractTime)
                .append(extractStatus)
                .toHashCode();
    }

    @Override
    public String toString() {
        return "DataExtractStatus{"
                + "id='" + id + '\''
                + ", extractName='" + extractName + '\''
                + ", extractTime=" + extractTime
                + ", extractStatus='" + extractStatus + '\''
                + '}';
    }
}
