package eum.item.domain.lootbox.application.repository;

import eum.item.domain.lootbox.entity.LootBoxItem;
import eum.item.domain.lootbox.entity.LootBoxItemId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LootBoxItemRepository extends JpaRepository<LootBoxItem, LootBoxItemId> {
    List<LootBoxItem> findByLootBoxId(Long lootBoxId);
}
