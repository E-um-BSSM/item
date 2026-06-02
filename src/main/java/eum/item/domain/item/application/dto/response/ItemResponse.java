package eum.item.domain.item.application.dto.response;

import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.ItemRarity;
import eum.item.domain.item.entity.ItemType;

import java.time.LocalDateTime;

public record ItemResponse(
        Long id,
        String name,
        String description,
        ItemType type,
        Long price,
        ItemRarity rarity,
        String imageUrl,
        boolean isAvailable,
        LocalDateTime createdAt
) {
    public static ItemResponse from(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getType(),
                item.getPrice(),
                item.getRarity(),
                item.getImageUrl(),
                item.isAvailable(),
                item.getCreatedAt()
        );
    }
}
