package org.example.demoairbnb2.util.pagination;

import org.springframework.data.mongodb.core.query.Query;

public class PaginationBuilder {

    private PaginationBuilder() {
    }

    public static Query appendPagination(final Query query, PaginationParameters searchParameters) {
        if (searchParameters == null ) {
            searchParameters = new PaginationParameters(null, null);
        }

        var limit = searchParameters.limit();
        var offset = searchParameters.offset();

        if (limit != null) {
            query.limit(limit);
        }

        if (offset != null) {
            query.skip(offset);
        }
        return query;
    }
}
