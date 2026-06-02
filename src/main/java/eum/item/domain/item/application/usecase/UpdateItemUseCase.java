package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.request.ItemUpdateRequest;
import eum.item.domain.item.application.dto.response.ItemResponse;
import eum.item.domain.item.application.exception.ItemNotFoundException;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.entity.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateItemUseCase {

    private final ItemRepository itemRepository;

    @Transactional
    public ItemResponse execute(Long itemId, ItemUpdateRequest request) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + itemId));

        item.update(
                request.name(),
                request.description(),
                request.price(),
                request.rarity(),
                request.imageUrl(),
                request.isAvailable()
        );

        return ItemResponse.from(item);
    }
}
