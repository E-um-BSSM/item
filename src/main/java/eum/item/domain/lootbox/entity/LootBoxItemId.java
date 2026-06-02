package eum.item.domain.lootbox.entity;

import java.io.Serializable;
import java.util.Objects;

public class LootBoxItemId implements Serializable {

    private Long lootBox;
    private Long item;

    public LootBoxItemId() {}

    public LootBoxItemId(Long lootBox, Long item) {
        this.lootBox = lootBox;
        this.item = item;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LootBoxItemId that)) return false;
        return Objects.equals(lootBox, that.lootBox) && Objects.equals(item, that.item);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lootBox, item);
    }
}
