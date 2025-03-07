//package com.marksandspencer.dataextract.factory;
//
//import com.mongodb.client.MongoClient;
//import com.mongodb.client.MongoClients;
//import io.micronaut.context.annotation.Factory;
//import io.micronaut.context.annotation.Value;
//import jakarta.inject.Singleton;
//
//@Factory
//public class MongoClientFactory {
//
//    private final String mongoUri;
//
//    public MongoClientFactory(@Value("${mongodb.uri}") String mongoUri) {
//        this.mongoUri = mongoUri;
//    }
//
//    @Singleton
//    public MongoClient mongoClient() {
//        return MongoClients.create(mongoUri);
//    }
//}
