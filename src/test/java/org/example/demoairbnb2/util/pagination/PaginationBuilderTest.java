package org.example.demoairbnb2.util.pagination;

import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.core.query.Query;

import static org.assertj.core.api.Assertions.assertThat;

class PaginationBuilderTest {

    @Test
    void fail_testNullSearchParameters() {
        Query query = new Query();
        assertThat(query.getLimit()).isZero();
        assertThat(query.getSkip()).isZero();

        PaginationBuilder.appendPagination(query, null);

        assertThat(query.getLimit()).isEqualTo(10);
        assertThat(query.getSkip()).isZero();
    }

    @Test
    void fail_testEmptySearchParameters() {
        Query query = new Query();
        PaginationBuilder.appendPagination(query, new PaginationParameters(null, null));

        assertThat(query.getLimit()).isEqualTo(10);
        assertThat(query.getSkip()).isZero();
    }

    @Test
    void test_testCorrectParams() {
        Query query = new Query();
        var offset = 100;
        var limit = 50;
        PaginationBuilder.appendPagination(query, new PaginationParameters(offset, limit));
        assertThat(query.getLimit()).isEqualTo(limit);
        assertThat(query.getSkip()).isEqualTo(offset);
    }
}
