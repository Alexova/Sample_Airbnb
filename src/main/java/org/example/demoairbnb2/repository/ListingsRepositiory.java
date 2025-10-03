package org.example.demoairbnb2.repository;

import org.example.demoairbnb2.document.AirbnbListingDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ListingsRepositiory extends MongoRepository<AirbnbListingDocument, String> {
}
