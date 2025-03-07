package com.marksandspencer.dataextract.testdata;

import io.micronaut.data.repository.CrudRepository;
import io.micronaut.data.repository.PageableRepository;

public interface MongoTestRepository extends PageableRepository<TestData, String> {
}
