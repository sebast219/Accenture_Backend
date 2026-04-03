package com.accenture.franchise.infrastructure.persistence.mongo;

import com.mongodb.client.model.Sorts;
import com.mongodb.reactivestreams.client.MongoClient;
import com.mongodb.reactivestreams.client.MongoClients;
import com.mongodb.reactivestreams.client.MongoCollection;
import com.mongodb.reactivestreams.client.MongoDatabase;
import org.bson.Document;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@Testcontainers(disabledWithoutDocker = true)
class MongoIntegrationSmokeTest {

    @Container
    static final MongoDBContainer mongo = new MongoDBContainer("mongo:7.0");

    @Test
    void shouldQueryTopStockProductPerBranchUsingMongoSort() {
        MongoClient client = MongoClients.create(mongo.getReplicaSetUrl());
        MongoDatabase database = client.getDatabase("franchisedb");
        MongoCollection<Document> collection = database.getCollection("products");

        Document p1 = new Document("name", "A").append("branchId", "b-1").append("stock", 10);
        Document p2 = new Document("name", "B").append("branchId", "b-1").append("stock", 50);
        Document p3 = new Document("name", "C").append("branchId", "b-1").append("stock", 20);

        Mono<String> topProductName = Mono.from(collection.drop())
                .thenMany(collection.insertMany(java.util.List.of(p1, p2, p3)))
                .thenMany(collection.find(new Document("branchId", "b-1"))
                        .sort(Sorts.descending("stock"))
                        .limit(1))
                .next()
                .map(doc -> doc.getString("name"));

        StepVerifier.create(topProductName)
                .expectNext("B")
                .verifyComplete();

        client.close();
    }
}
