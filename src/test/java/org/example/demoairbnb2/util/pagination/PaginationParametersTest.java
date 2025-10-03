package org.example.demoairbnb2.util.pagination;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PaginationParametersTest {

    @Test
    void test_testNullValuesSetToDefaults() {
        PaginationParameters paginationParameters = new PaginationParameters(null, null);
        assertThat(paginationParameters.limit()).isEqualTo(10);
        assertThat(paginationParameters.offset()).isZero();
    }

    @Test
    void test_testCorrectValuesSet() {
        PaginationParameters paginationParameters = new PaginationParameters(10, 20);
        assertThat(paginationParameters.limit()).isEqualTo(20);
        assertThat(paginationParameters.offset()).isEqualTo(10);
    }

    @Test
    void test_testIncorrectOffsetValuesSetToDefaults() {
        PaginationParameters paginationParameters = new PaginationParameters(-1, null);
        assertThat(paginationParameters.offset()).isZero();
    }

    @Test
    void test_testCorrectLimitValuesSet() {
        PaginationParameters paginationParameters = new PaginationParameters(null, 5);
        assertThat(paginationParameters.limit()).isEqualTo(10);

        paginationParameters = new PaginationParameters(null, 500);
        assertThat(paginationParameters.limit()).isEqualTo(10);
    }
}
