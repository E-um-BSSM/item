package eum.item.domain.item.application.repository;

import eum.item.domain.item.entity.ItemType;
import eum.item.domain.item.entity.UserItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserItemRepository extends JpaRepository<UserItem, Long> {
    List<UserItem> findByUserId(String userId);
    Optional<UserItem> findByUserIdAndItemId(String userId, Long itemId);
    boolean existsByUserIdAndItemId(String userId, Long itemId);

    @Query("SELECT ui FROM UserItem ui JOIN ui.item i WHERE ui.userId = :userId AND i.type = :type AND ui.isEquipped = true")
    Optional<UserItem> findEquippedByUserIdAndItemType(@Param("userId") String userId, @Param("type") ItemType type);
}
