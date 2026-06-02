package eum.item.domain.lootbox.entity;

import eum.item.domain.item.entity.Item;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loot_box_items")
@IdClass(LootBoxItemId.class)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class LootBoxItem {

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loot_box_id", nullable = false)
    private LootBox lootBox;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @Column(nullable = false)
    private Integer weight;
}
