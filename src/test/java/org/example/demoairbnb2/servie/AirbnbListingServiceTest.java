package org.example.demoairbnb2.servie;

import org.bson.Document;
import org.example.demoairbnb2.document.AirbnbListingDocument;
import org.example.demoairbnb2.dto.query.AirbnbListingSearchParams;
import org.example.demoairbnb2.repository.ListingsRepositiory;
import org.example.demoairbnb2.util.exeption.RestException;
import org.example.demoairbnb2.util.pagination.PaginationParameters;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class AirbnbListingServiceTest {

    @Mock
    MongoTemplate mongo;
    @Mock
    ListingsRepositiory listingsRepositiory;
    @InjectMocks
    AirbnbListingService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getListing_emptyParams_returnsAll_findCalledWithEmptyQuery() {
        var expected = List.of(new AirbnbListingDocument(), new AirbnbListingDocument());
        when(mongo.find(any(Query.class), eq(AirbnbListingDocument.class))).thenReturn(expected);

        var out =
                service.getListings(
                        new AirbnbListingSearchParams(null, null, null), new PaginationParameters(null, null));

        ArgumentCaptor<Query> captor = ArgumentCaptor.forClass(Query.class);
        verify(mongo).find(captor.capture(), eq(AirbnbListingDocument.class));

        Document q = captor.getValue().getQueryObject();
        assertThat(q).isEmpty();
        assertThat(out.size()).isSameAs(expected.size());
    }

    @Test
    void getListing_filters_onlyValidAndNumericParams() {
        var expected = List.of(new AirbnbListingDocument(), new AirbnbListingDocument());
        when(mongo.find(any(Query.class), eq(AirbnbListingDocument.class))).thenReturn(expected);

        AirbnbListingSearchParams params = new AirbnbListingSearchParams(1, 3, 5);
        var out = service.getListings(params, new PaginationParameters(null, null));

        ArgumentCaptor<Query> captor = ArgumentCaptor.forClass(Query.class);
        verify(mongo).find(captor.capture(), eq(AirbnbListingDocument.class));

        Document q = captor.getValue().getQueryObject();
        assertThat(q).containsEntry("bedrooms", 3);
        assertThat(q).containsEntry("accommodates", 5);
        assertThat(q).containsEntry("beds", 1);
        assertThat(out.size()).isSameAs(expected.size());
    }

    @Test
    void getRandomListing_objects_found() {
        var expected = new AirbnbListingDocument();
        when(mongo.findOne(any(Query.class), eq(AirbnbListingDocument.class))).thenReturn(expected);

        var out = service.getRandomListing();
        assertThat(expected).usingRecursiveComparison().isEqualTo(out);
    }

    @Test
    void getRandomListing_objects_notFound() {
        when(mongo.findOne(any(Query.class), eq(AirbnbListingDocument.class))).thenReturn(null);
        RestException ex = assertThrows(RestException.class, () -> service.getRandomListing());
        assertThat(ex.getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void getById_idFound() {
        String id = "100056";
        var expected = new AirbnbListingDocument();
        expected.setId(id);
        when(listingsRepositiory.findById(id)).thenReturn(Optional.of(expected));
        var out = service.getById(id);
        assertThat(expected).usingRecursiveComparison().isEqualTo(out);
    }

    @Test
    void getById_idNotFound() {
        when(mongo.findOne(any(Query.class), eq(AirbnbListingDocument.class))).thenReturn(null);
        RestException ex = assertThrows(RestException.class, () -> service.getById("100056"));
        assertThat(ex.getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(ex.getMessage()).isEqualTo("Listing with id:100056 not found");
    }

    @Test
    void getById_idNotPassed() throws NoSuchMethodException {
        var validator = jakarta.validation.Validation.buildDefaultValidatorFactory().getValidator();

        var method = AirbnbListingService.class.getMethod("getById", String.class);
        var violations =
                validator
                        .forExecutables()
                        .validateParameters(
                                new AirbnbListingService(mongo, listingsRepositiory), method, new Object[]{" "});

        assertFalse(violations.isEmpty());
    }
}
