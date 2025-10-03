package org.example.demoairbnb2.servie;

import org.example.demoairbnb2.dto.AirbnbListing;
import org.example.demoairbnb2.dto.IdResponse;
import org.example.demoairbnb2.dto.query.AirbnbListingSearchParams;
import org.example.demoairbnb2.repository.ListingsRepositiory;
import org.example.demoairbnb2.util.MongoTestUtils;
import org.example.demoairbnb2.util.pagination.PaginationParameters;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataMongoTest
@Testcontainers
class AirbnbListingServiceIT {

    @Container
    static MongoDBContainer mongo = new MongoDBContainer("mongo:7");

    @DynamicPropertySource
    static void mongoProps(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", mongo::getReplicaSetUrl);
    }

    @Autowired MongoTemplate mongoTemplate;
    @Autowired ListingsRepositiory listingsRepositiory;
    AirbnbListingService service;

    @BeforeEach
    public void setUp() {
        MongoTestUtils.loadDataset(mongo, "AirbnbListingServiceIT.json");
        service = new AirbnbListingService(mongoTemplate, listingsRepositiory);
    }

    @Test
    void testFindOne() {
        AirbnbListingService service = new AirbnbListingService(mongoTemplate, listingsRepositiory);
        AirbnbListing result = service.getRandomListing();
        assertThat(result).isNotNull();
    }

    @Test
    void checkGetListingsBedroomsParam() {
        AirbnbListingSearchParams params = new AirbnbListingSearchParams(null   , 2, null);
        List<IdResponse> result = service.getListings(params, new PaginationParameters(0, 10));
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(4);
    }

    @Test
    void checkGetListingsAccommodatesParam() {
        AirbnbListingSearchParams params = new AirbnbListingSearchParams(null   , null, 8);
        List<IdResponse> result = service.getListings(params, new PaginationParameters(0, 10));
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(3);
    }

    @Test
    void checkGetListingsBedsParam() {
        AirbnbListingSearchParams params = new AirbnbListingSearchParams(7   , null, null);
        List<IdResponse> result = service.getListings(params, new PaginationParameters(0, 10));
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(1);
    }

    @Test
    void getListingsCheckAllParams() {
        AirbnbListingSearchParams params = new AirbnbListingSearchParams(5   , 2, 8);
        List<IdResponse> result = service.getListings(params, new PaginationParameters(0, 10));

        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(1);
        assertThat(result.get(0).getId()).isEqualTo("10519173");
    }
}
