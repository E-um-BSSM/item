package eum.item.domain.lootbox.application.repository;

import eum.item.domain.lootbox.entity.LootBox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LootBoxRepository extends JpaRepository<LootBox, Long> {
    List<LootBox> findByIsAvailableTrue();
}
