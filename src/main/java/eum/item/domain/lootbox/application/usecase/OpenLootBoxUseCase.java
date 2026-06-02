package eum.item.domain.lootbox.application.usecase;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.repository.UserItemRepository;
import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.UserItem;
import eum.item.domain.lootbox.application.exception.LootBoxNotFoundException;
import eum.item.domain.lootbox.application.repository.LootBoxItemRepository;
import eum.item.domain.lootbox.application.repository.LootBoxRepository;
import eum.item.domain.lootbox.entity.LootBox;
import eum.item.domain.lootbox.entity.LootBoxItem;
import eum.item.global.client.TransactionClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OpenLootBoxUseCase {

    private final LootBoxRepository lootBoxRepository;
    private final LootBoxItemRepository lootBoxItemRepository;
    private final UserItemRepository userItemRepository;
    private final TransactionClient transactionClient;

    private final Random random = new Random();

    @Transactional
    public UserItemResponse execute(String userId, Long lootBoxId) {
        LootBox lootBox = lootBoxRepository.findById(lootBoxId)
                .orElseThrow(() -> new LootBoxNotFoundException("LootBox not found: " + lootBoxId));

        // Spend currency
        transactionClient.spend(userId, lootBox.getPrice(), "Open loot box: " + lootBox.getName());

        // Select random item based on weight
        List<LootBoxItem> lootBoxItems = lootBoxItemRepository.findByLootBoxId(lootBoxId);
        if (lootBoxItems.isEmpty()) {
            throw new RuntimeException("LootBox has no items configured: " + lootBoxId);
        }

        Item selectedItem = selectRandomItem(lootBoxItems);

        // Grant item to user (or skip if already owned)
        UserItem userItem = userItemRepository.findByUserIdAndItemId(userId, selectedItem.getId())
                .orElseGet(() -> {
                    UserItem newItem = UserItem.builder()
                            .userId(userId)
                            .item(selectedItem)
                            .isEquipped(false)
                            .build();
                    return userItemRepository.save(newItem);
                });

        return UserItemResponse.from(userItem);
    }

    private Item selectRandomItem(List<LootBoxItem> lootBoxItems) {
        int totalWeight = lootBoxItems.stream()
                .mapToInt(LootBoxItem::getWeight)
                .sum();

        int roll = random.nextInt(totalWeight);
        int cumulative = 0;

        for (LootBoxItem lootBoxItem : lootBoxItems) {
            cumulative += lootBoxItem.getWeight();
            if (roll < cumulative) {
                return lootBoxItem.getItem();
            }
        }

        // Fallback (should never happen)
        return lootBoxItems.get(lootBoxItems.size() - 1).getItem();
    }
}
