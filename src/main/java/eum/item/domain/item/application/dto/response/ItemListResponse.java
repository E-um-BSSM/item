package eum.item.domain.item.application.dto.response;

import java.util.List;

public record ItemListResponse(
        List<ItemResponse> items,
        int page,
        int size,
        long totalElements,
        int totalPages
) {}
