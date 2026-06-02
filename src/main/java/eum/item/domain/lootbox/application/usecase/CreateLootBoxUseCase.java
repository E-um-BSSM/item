package eum.item.domain.lootbox.application.usecase;

import eum.item.domain.item.application.exception.ItemNotFoundException;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.entity.Item;
import eum.item.domain.lootbox.application.dto.request.LootBoxCreateRequest;
import eum.item.domain.lootbox.application.dto.response.LootBoxResponse;
import eum.item.domain.lootbox.application.repository.LootBoxItemRepository;
import eum.item.domain.lootbox.application.repository.LootBoxRepository;
import eum.item.domain.lootbox.entity.LootBox;
import eum.item.domain.lootbox.entity.LootBoxItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CreateLootBoxUseCase {

    private final LootBoxRepository lootBoxRepository;
    private final LootBoxItemRepository lootBoxItemRepository;
    private final ItemRepository itemRepository;

    @Transactional
    public LootBoxResponse execute(LootBoxCreateRequest request) {
        LootBox lootBox = LootBox.builder()
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .isAvailable(request.isAvailable())
                .build();

        LootBox saved = lootBoxRepository.save(lootBox);

        if (request.items() != null && !request.items().isEmpty()) {
            List<LootBoxItem> lootBoxItems = new ArrayList<>();
            for (LootBoxCreateRequest.LootBoxItemEntry entry : request.items()) {
                Item item = itemRepository.findById(entry.itemId())
                        .orElseThrow(() -> new ItemNotFoundException("Item not found: " + entry.itemId()));

                LootBoxItem lootBoxItem = LootBoxItem.builder()
                        .lootBox(saved)
                        .item(item)
                        .weight(entry.weight())
                        .build();
                lootBoxItems.add(lootBoxItem);
            }
            lootBoxItemRepository.saveAll(lootBoxItems);
        }

        return LootBoxResponse.from(saved);
    }
}
