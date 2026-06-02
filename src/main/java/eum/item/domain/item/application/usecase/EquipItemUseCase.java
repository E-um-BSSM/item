package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.exception.ItemNotOwnedException;
import eum.item.domain.item.application.repository.UserItemRepository;
import eum.item.domain.item.entity.ItemType;
import eum.item.domain.item.entity.UserItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipItemUseCase {

    private final UserItemRepository userItemRepository;

    @Transactional
    public UserItemResponse execute(String userId, Long itemId) {
        UserItem userItem = userItemRepository.findByUserIdAndItemId(userId, itemId)
                .orElseThrow(() -> new ItemNotOwnedException("You do not own item: " + itemId));

        ItemType type = userItem.getItem().getType();

        // Unequip any currently equipped item of the same type
        Optional<UserItem> currentlyEquipped = userItemRepository.findEquippedByUserIdAndItemType(userId, type);
        currentlyEquipped.ifPresent(equipped -> {
            if (!equipped.getId().equals(userItem.getId())) {
                equipped.unequip();
            }
        });

        userItem.equip();

        return UserItemResponse.from(userItem);
    }
}
