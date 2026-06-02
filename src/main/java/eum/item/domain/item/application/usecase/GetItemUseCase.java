package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.ItemResponse;
import eum.item.domain.item.application.exception.ItemNotFoundException;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.entity.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetItemUseCase {

    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public ItemResponse execute(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found: " + itemId));
        return ItemResponse.from(item);
    }
}
