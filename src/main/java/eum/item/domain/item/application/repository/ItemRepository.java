package eum.item.domain.item.application.repository;

import eum.item.domain.item.entity.Item;
import eum.item.domain.item.entity.ItemType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
    Page<Item> findByIsAvailableTrue(Pageable pageable);
    Page<Item> findByTypeAndIsAvailableTrue(ItemType type, Pageable pageable);
}
