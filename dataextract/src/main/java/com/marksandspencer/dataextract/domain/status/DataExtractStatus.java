package com.marksandspencer.dataextract.domain.status;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;
import org.bson.types.ObjectId;

import java.time.Instant;

@Data
@Introspected
@Serdeable
@MappedEntity(value = "StandAloneDataExtractStatus")
public class DataExtractStatus {

    public DataExtractStatus(final String extractName, final Instant extractTime, final ExtractStatus extractStatus) {
        this.extractName = extractName;
        this.extractTime = extractTime;
        this.extractStatus = extractStatus;
    }

    @Id
    private ObjectId id;

    private String extractName;

    private Instant extractTime;

    private ExtractStatus extractStatus;

}
