package com.albinos.catalogo.domain.pagination;

import java.util.List;

public record Pagination<T>(
        int currentpage,
        int perPage,
        long total,
        List<T> items
) {
}
