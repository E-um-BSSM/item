package eum.item.domain.item.application.usecase;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.repository.UserItemRepository;
import eum.item.domain.item.entity.UserItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMyItemListUseCase {

    private final UserItemRepository userItemRepository;

    @Transactional(readOnly = true)
    public List<UserItemResponse> execute(String userId) {
        List<UserItem> userItems = userItemRepository.findByUserId(userId);
        return userItems.stream()
                .map(UserItemResponse::from)
                .toList();
    }
}
