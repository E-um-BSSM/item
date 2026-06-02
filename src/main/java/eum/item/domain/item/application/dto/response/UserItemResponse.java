package eum.item.domain.item.application.dto.response;

import eum.item.domain.item.entity.UserItem;

import java.time.LocalDateTime;

public record UserItemResponse(
        Long userItemId,
        Long itemId,
        String itemName,
        String itemDescription,
        String itemType,
        String itemRarity,
        String imageUrl,
        boolean isEquipped,
        LocalDateTime acquiredAt
) {
    public static UserItemResponse from(UserItem userItem) {
        return new UserItemResponse(
                userItem.getId(),
                userItem.getItem().getId(),
                userItem.getItem().getName(),
                userItem.getItem().getDescription(),
                userItem.getItem().getType().name(),
                userItem.getItem().getRarity().name(),
                userItem.getItem().getImageUrl(),
                userItem.isEquipped(),
                userItem.getAcquiredAt()
        );
    }
}
