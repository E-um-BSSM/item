package eum.item.domain.lootbox.adapter.controller;

import eum.item.domain.item.application.dto.response.UserItemResponse;
import eum.item.domain.lootbox.application.dto.request.LootBoxCreateRequest;
import eum.item.domain.lootbox.application.dto.response.LootBoxResponse;
import eum.item.domain.lootbox.application.usecase.CreateLootBoxUseCase;
import eum.item.domain.lootbox.application.usecase.GetLootBoxListUseCase;
import eum.item.domain.lootbox.application.usecase.OpenLootBoxUseCase;
import eum.item.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loot-boxes")
@RequiredArgsConstructor
public class LootBoxController {

    private final GetLootBoxListUseCase getLootBoxListUseCase;
    private final OpenLootBoxUseCase openLootBoxUseCase;
    private final CreateLootBoxUseCase createLootBoxUseCase;

    // ===== Public endpoint =====

    @GetMapping
    public ResponseEntity<ApiResponse<List<LootBoxResponse>>> getLootBoxList() {
        List<LootBoxResponse> response = getLootBoxListUseCase.execute();
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    // ===== Auth required endpoints =====

    @PostMapping("/{lootBoxId}/open")
    public ResponseEntity<ApiResponse<UserItemResponse>> openLootBox(
            @AuthenticationPrincipal String userId,
            @PathVariable Long lootBoxId
    ) {
        UserItemResponse response = openLootBoxUseCase.execute(userId, lootBoxId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    // ===== Admin endpoint =====

    @PostMapping
    public ResponseEntity<ApiResponse<LootBoxResponse>> createLootBox(
            @Valid @RequestBody LootBoxCreateRequest request
    ) {
        LootBoxResponse response = createLootBoxUseCase.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }
}
