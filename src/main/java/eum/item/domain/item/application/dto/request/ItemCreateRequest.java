package eum.item.domain.item.application.dto.request;

import eum.item.domain.item.entity.ItemRarity;
import eum.item.domain.item.entity.ItemType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ItemCreateRequest(
        @NotBlank String name,
        String description,
        @NotNull ItemType type,
        @NotNull @Min(0) Long price,
        ItemRarity rarity,
        String imageUrl,
        boolean isAvailable
) {}
