package org.example.demoairbnb2.util.pagination;

public record PaginationParameters(Integer offset, Integer limit) {
    public PaginationParameters {
        limit = limit == null || limit < 10 || limit > 100 ? 10 : limit;
        offset = (offset == null || offset < 0) ? 0 : offset;
    }
}
