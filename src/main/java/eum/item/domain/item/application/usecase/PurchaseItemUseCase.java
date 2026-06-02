package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.exception.ItemAlreadyOwnedException;
import eum.item.domain.item.application.exception.ItemNotFoundException;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.application.repository.UserItemRepository;
import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.UserItem;
import eum.item.global.client.TransactionClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PurchaseItemUseCase {

    private final ItemRepository itemRepository;
    private final UserItemRepository userItemRepository;
    private final TransactionClient transactionClient;

    @Transactional
    public UserItemResponse execute(String userId, Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + itemId));

        if (userItemRepository.existsByUserIdAndItemId(userId, itemId)) {
            throw new ItemAlreadyOwnedException("Already owned item: " + itemId);
        }

        // Call transaction-service to spend currency (rollback on failure)
        transactionClient.spend(userId, item.getPrice(), "Purchase item: " + item.getName());

        UserItem userItem = UserItem.builder()
                .userId(userId)
                .item(item)
                .isEquipped(false)
                .build();

        UserItem saved = userItemRepository.save(userItem);
        return UserItemResponse.from(saved);
    }
}
