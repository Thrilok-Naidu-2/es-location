package com.marksandspencer.dataextract.repository;

import com.marksandspencer.dataextract.domain.status.DataExtractStatus;
import io.micronaut.context.annotation.Executable;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.annotation.QueryHint;
import io.micronaut.data.mongodb.annotation.MongoFindQuery;
import io.micronaut.data.mongodb.annotation.MongoRepository;
import io.micronaut.data.mongodb.annotation.MongoUpdateQuery;
import io.micronaut.data.repository.CrudRepository;
import jakarta.annotation.Nullable;
import org.bson.types.ObjectId;

@MongoRepository
public interface DataExtractStatusRepository extends CrudRepository<DataExtractStatus, ObjectId> {
//
//    @Executable
//    @MongoFindQuery("{ extractName: :extractName }")
    @Nullable DataExtractStatus findByExtractName(String extractName); //d-5

//    @Query(value = "{ 'extractName': ?1 }", update = "{ '$set': ?2 }", upsert = true)
//    void updateOrSave(String extractName, DataExtractStatus newData);
//
//    default void saveOrUpdate(String extractName, DataExtractStatus newData) {
//        findByExtractName(extractName).ifPresentOrElse(
//                existingData -> {
//                    existingData.setExtractTime(newData.getExtractTime());
//                    existingData.setExtractStatus(newData.getExtractStatus());
//                    update(existingData);
//                },
//                () -> save(newData)
//        );
//    }
}
