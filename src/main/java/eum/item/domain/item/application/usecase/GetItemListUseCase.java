package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.ItemListResponse;
import eum.item.domain.item.application.dto.response.ItemResponse;
import eum.item.domain.item.application.repository.ItemRepository;
import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.ItemType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetItemListUseCase {

    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public ItemListResponse execute(ItemType type, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<Item> itemPage;
        if (type != null) {
            itemPage = itemRepository.findByTypeAndIsAvailableTrue(type, pageable);
        } else {
            itemPage = itemRepository.findByIsAvailableTrue(pageable);
        }

        List<ItemResponse> items = itemPage.getContent().stream()
                .map(ItemResponse::from)
                .toList();

        return new ItemListResponse(
                items,
                itemPage.getNumber(),
                itemPage.getSize(),
                itemPage.getTotalElements(),
                itemPage.getTotalPages()
        );
    }
}
