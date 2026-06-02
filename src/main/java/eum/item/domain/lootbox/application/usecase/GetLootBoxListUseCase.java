package eum.item.domain.lootbox.application.usecase;

import eum.item.domain.lootbox.application.dto.response.LootBoxResponse;
import eum.item.domain.lootbox.application.repository.LootBoxRepository;
import eum.item.domain.lootbox.entity.LootBox;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetLootBoxListUseCase {

    private final LootBoxRepository lootBoxRepository;

    @Transactional(readOnly = true)
    public List<LootBoxResponse> execute() {
        List<LootBox> lootBoxes = lootBoxRepository.findByIsAvailableTrue();
        return lootBoxes.stream()
                .map(LootBoxResponse::from)
                .toList();
    }
}
