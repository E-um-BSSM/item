package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.request.ItemCreateRequest;
import eum.item.domain.item.application.dto.response.ItemResponse;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.ItemRarity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateItemUseCase {

    private final ItemRepository itemRepository;

    @Transactional
    public ItemResponse execute(ItemCreateRequest request) {
        Item item = Item.builder()
                .name(request.name())
                .description(request.description())
                .type(request.type())
                .price(request.price())
                .rarity(request.rarity() != null ? request.rarity() : ItemRarity.COMMON)
                .imageUrl(request.imageUrl())
                .isAvailable(request.isAvailable())
                .build();

        Item saved = itemRepository.save(item);
        return ItemResponse.from(saved);
    }
}
