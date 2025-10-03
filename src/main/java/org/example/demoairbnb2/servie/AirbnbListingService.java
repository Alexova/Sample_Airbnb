package org.example.demoairbnb2.servie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.demoairbnb2.document.AirbnbListingDocument;
import org.example.demoairbnb2.document.ListingSearchParameters;
import org.example.demoairbnb2.dto.AirbnbListing;
import org.example.demoairbnb2.dto.IdResponse;
import org.example.demoairbnb2.dto.query.AirbnbListingSearchParams;
import org.example.demoairbnb2.repository.ListingsRepositiory;
import org.example.demoairbnb2.util.exeption.RestException;
import org.example.demoairbnb2.util.pagination.PaginationBuilder;
import org.example.demoairbnb2.util.pagination.PaginationParameters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

@Validated
@Service
public class AirbnbListingService {
    private static final Logger logger = LoggerFactory.getLogger(AirbnbListingService.class);

    private final MongoTemplate mongoTemplate;
    private final ListingsRepositiory listingsRepositiory;

    public AirbnbListingService(
            MongoTemplate mongoTemplate, ListingsRepositiory listingsRepositiory) {
        this.mongoTemplate = mongoTemplate;
        this.listingsRepositiory = listingsRepositiory;
    }

    public AirbnbListing getRandomListing() {
        logger.info("Querying a random listing from database");
        Optional<AirbnbListingDocument> listing =
                Optional.ofNullable(mongoTemplate.findOne(new Query(), AirbnbListingDocument.class));
        if (listing.isPresent()) {
            logger.info("Found a listing in database: {}", listing.get().getId());
            AirbnbListing response = new AirbnbListing();
            BeanUtils.copyProperties(listing.get(), response);
            return response;
        } else {
            throw new RestException(HttpStatus.NOT_FOUND, "Listing not found");
        }
    }

    public List<IdResponse> getListings(
            AirbnbListingSearchParams searchParams, PaginationParameters pagination) {
        logger.info("Querying a listings from database, params: {} {}", searchParams, pagination);
        Query query = buildSearchQuery(searchParams);
        PaginationBuilder.appendPagination(query, pagination);
        List<AirbnbListingDocument> listings = mongoTemplate.find(query, AirbnbListingDocument.class);
        return listings.stream().map(listing -> new IdResponse(listing.getId())).toList();
    }

    private static Query buildSearchQuery(AirbnbListingSearchParams searchParams) {
        Query query = new Query();
        addEqIfPresent(query, ListingSearchParameters.BEDS.getFieldName(), searchParams.beds());
        addEqIfPresent(query, ListingSearchParameters.BEDROOMS.getFieldName(), searchParams.bedrooms());
        addEqIfPresent(
                query, ListingSearchParameters.ACCOMMODATES.getFieldName(), searchParams.accommodates());
        query.fields().include(AirbnbListing.Fields.OBJECT_ID.getField());
        return query;
    }

    private static <T> void addEqIfPresent(Query q, String field, T value) {
        if (value != null) q.addCriteria(Criteria.where(field).is(value));
    }

    public AirbnbListing getById(@NotNull @NotBlank String id) {
        logger.info("Querying a listings from database, id: {}", id);
        Optional<AirbnbListingDocument> listing = listingsRepositiory.findById(id);
        listing.orElseThrow(
                () ->
                        new RestException(
                                HttpStatus.NOT_FOUND, String.format("Listing with id:%s not found", id)));
        AirbnbListing response = new AirbnbListing();
        BeanUtils.copyProperties(listing.get(), response);
        return response;
    }
}
