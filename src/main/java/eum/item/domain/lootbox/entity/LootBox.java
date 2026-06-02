package eum.item.domain.lootbox.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loot_boxes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class LootBox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Long price;

    @Column(name = "is_available", nullable = false)
    private boolean isAvailable;
}
