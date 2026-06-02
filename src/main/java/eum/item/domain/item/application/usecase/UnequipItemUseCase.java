package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.exception.ItemNotOwnedException;
import eum.item.domain.item.application.repository.UserItemRepository;
import eum.item.domain.item.entity.UserItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UnequipItemUseCase {

    private final UserItemRepository userItemRepository;

    @Transactional
    public UserItemResponse execute(String userId, Long itemId) {
        UserItem userItem = userItemRepository.findByUserIdAndItemId(userId, itemId)
                .orElseThrow(() -> new ItemNotOwnedException("You do not own item: " + itemId));

        userItem.unequip();

        return UserItemResponse.from(userItem);
    }
}
