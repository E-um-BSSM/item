package eum.item.domain.item.application.dto.request;

import eum.item.domain.item.entity.ItemRarity;
import jakarta.validation.constraints.Min;

public record ItemUpdateRequest(
        String name,
        String description,
        @Min(0) Long price,
        ItemRarity rarity,
        String imageUrl,
        boolean isAvailable
) {}
