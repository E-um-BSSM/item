package eum.item.domain.lootbox.application.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record LootBoxCreateRequest(
        @NotBlank String name,
        String description,
        @NotNull @Min(0) Long price,
        boolean isAvailable,
        List<LootBoxItemEntry> items
) {
    public record LootBoxItemEntry(
            @NotNull Long itemId,
            @NotNull @Min(1) Integer weight
    ) {}
}
