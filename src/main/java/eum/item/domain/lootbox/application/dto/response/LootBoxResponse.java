package eum.item.domain.lootbox.application.dto.response;

import eum.item.domain.lootbox.entity.LootBox;

public record LootBoxResponse(
        Long id,
        String name,
        String description,
        Long price,
        boolean isAvailable
) {
    public static LootBoxResponse from(LootBox lootBox) {
        return new LootBoxResponse(
                lootBox.getId(),
                lootBox.getName(),
                lootBox.getDescription(),
                lootBox.getPrice(),
                lootBox.isAvailable()
        );
    }
}
