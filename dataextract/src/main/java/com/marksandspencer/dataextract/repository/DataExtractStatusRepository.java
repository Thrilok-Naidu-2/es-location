package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.repository.CrudRepository;
import jakarta.annotation.Nullable;
import org.bson.types.ObjectId;

@MongoRepository
public interface DataExtractStatusRepository extends CrudRepository<DataExtractStatus, ObjectId> {

    @Nullable DataExtractStatus findByExtractName(String extractName);

}
