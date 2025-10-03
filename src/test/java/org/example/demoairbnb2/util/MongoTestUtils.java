package org.example.demoairbnb2.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.mongodb.BasicDBObject;
import org.bson.Document;
import org.testcontainers.containers.MongoDBContainer;

import java.io.InputStream;
import java.util.List;

import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

public class MongoTestUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void loadDataset(MongoDBContainer mongo, String fileWithJson) {
        try (InputStream in = MongoTestUtils.class.getClassLoader().getResourceAsStream(fileWithJson)) {
            if (in == null) {
                throw new IllegalArgumentException("Resource not found: " + fileWithJson);
            }

            // Parse JSON array → list of generic maps
            List<Document> docs = MAPPER.readValue(in, new TypeReference<List<Document>>() {});

            // Connect to the container
            try (var client = MongoClients.create(mongo.getReplicaSetUrl())) {
                MongoDatabase db = client.getDatabase("sample_airbnb"); // default DB
                db.getCollection("listingsAndReviews").drop();
                db.createCollection("listingsAndReviews");
                MongoCollection<Document> col = db.getCollection("listingsAndReviews");
                col.insertMany(docs);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load dataset " + fileWithJson, e);
        }
    }
}


