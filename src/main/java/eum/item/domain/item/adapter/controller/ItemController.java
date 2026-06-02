package eum.item.domain.item.adapter.controller;

import eum.item.domain.item.application.dto.request.ItemCreateRequest;
import eum.item.domain.item.application.dto.request.ItemUpdateRequest;
import eum.item.domain.item.application.dto.response.ItemListResponse;
import eum.item.domain.item.application.dto.response.ItemResponse;
import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.item.application.usecase.*;
import eum.item.domain.item.entity.ItemType;
import eum.item.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final CreateItemUseCase createItemUseCase;
    private final GetItemListUseCase getItemListUseCase;
    private final GetItemUseCase getItemUseCase;
    private final UpdateItemUseCase updateItemUseCase;
    private final DeleteItemUseCase deleteItemUseCase;
    private final GetMyItemListUseCase getMyItemListUseCase;
    private final PurchaseItemUseCase purchaseItemUseCase;
    private final EquipItemUseCase equipItemUseCase;
    private final UnequipItemUseCase unequipItemUseCase;

    // ===== Public catalog endpoints =====

    @GetMapping
    public ResponseEntity<ApiResponse<ItemListResponse>> getItemList(
            @RequestParam(required = false) ItemType type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        ItemListResponse response = getItemListUseCase.execute(type, page, size);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<ApiResponse<ItemResponse>> getItem(@PathVariable Long itemId) {
        ItemResponse response = getItemUseCase.execute(itemId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    // ===== My items endpoints (auth required) =====

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<UserItemResponse>>> getMyItems(
            @AuthenticationPrincipal String userId
    ) {
        List<UserItemResponse> response = getMyItemListUseCase.execute(userId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PostMapping("/{itemId}/purchase")
    public ResponseEntity<ApiResponse<UserItemResponse>> purchaseItem(
            @AuthenticationPrincipal String userId,
            @PathVariable Long itemId
    ) {
        UserItemResponse response = purchaseItemUseCase.execute(userId, itemId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @PatchMapping("/{itemId}/equip")
    public ResponseEntity<ApiResponse<UserItemResponse>> equipItem(
            @AuthenticationPrincipal String userId,
            @PathVariable Long itemId
    ) {
        UserItemResponse response = equipItemUseCase.execute(userId, itemId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{itemId}/unequip")
    public ResponseEntity<ApiResponse<UserItemResponse>> unequipItem(
            @AuthenticationPrincipal String userId,
            @PathVariable Long itemId
    ) {
        UserItemResponse response = unequipItemUseCase.execute(userId, itemId);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    // ===== Admin endpoints (auth required) =====

    @PostMapping
    public ResponseEntity<ApiResponse<ItemResponse>> createItem(
            @Valid @RequestBody ItemCreateRequest request
    ) {
        ItemResponse response = createItemUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @PatchMapping("/{itemId}")
    public ResponseEntity<ApiResponse<ItemResponse>> updateItem(
            @PathVariable Long itemId,
            @Valid @RequestBody ItemUpdateRequest request
    ) {
        ItemResponse response = updateItemUseCase.execute(itemId, request);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<ApiResponse<Void>> deleteItem(@PathVariable Long itemId) {
        deleteItemUseCase.execute(itemId);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}
