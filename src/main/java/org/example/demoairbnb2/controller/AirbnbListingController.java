package org.example.demoairbnb2.controller;

import jakarta.validation.constraints.NotBlank;
import org.example.demoairbnb2.dto.AirbnbListing;
import org.example.demoairbnb2.dto.IdResponse;
import org.example.demoairbnb2.dto.query.AirbnbListingSearchParams;
import org.example.demoairbnb2.servie.AirbnbListingService;
import org.example.demoairbnb2.util.pagination.PaginationParameters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/listings")
public class AirbnbListingController {
    private static final Logger logger = LoggerFactory.getLogger(AirbnbListingController.class);

    private final AirbnbListingService listingService;

    public AirbnbListingController(AirbnbListingService listingService) {
        this.listingService = listingService;
    }

    @GetMapping("/random")
    public AirbnbListing getRandomListing() {
        logger.trace("Receive request to retrieve random listing");
        return listingService.getRandomListing();
    }

    @GetMapping()
    public ResponseEntity<List<IdResponse>> getListings(
            AirbnbListingSearchParams params, PaginationParameters pagination) {
        return ResponseEntity.ok(listingService.getListings(params, pagination));
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<AirbnbListing> getById(@NonNull @NotBlank @PathVariable String id) {
        return ResponseEntity.ok(listingService.getById(id));
    }
}
