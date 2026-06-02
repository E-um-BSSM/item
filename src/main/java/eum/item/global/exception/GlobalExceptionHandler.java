package eum.item.global.exception;

import eum.item.domain.item.application.exception.ItemAlreadyOwnedException;
import eum.item.domain.item.application.exception.ItemNotFoundException;
import eum.item.domain.item.application.exception.ItemNotOwnedException;
import eum.item.domain.lootbox.application.exception.LootBoxNotFoundException;
import eum.item.global.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> itemNotFoundHandler(ItemNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.fail("[ERROR: Item/NotFound] " + e.getMessage()));
    }

    @ExceptionHandler(ItemAlreadyOwnedException.class)
    public ResponseEntity<ApiResponse<String>> itemAlreadyOwnedHandler(ItemAlreadyOwnedException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.fail("[ERROR: Item/AlreadyOwned] " + e.getMessage()));
    }

    @ExceptionHandler(ItemNotOwnedException.class)
    public ResponseEntity<ApiResponse<String>> itemNotOwnedHandler(ItemNotOwnedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ApiResponse.fail("[ERROR: Item/NotOwned] " + e.getMessage()));
    }

    @ExceptionHandler(LootBoxNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> lootBoxNotFoundHandler(LootBoxNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.fail("[ERROR: LootBox/NotFound] " + e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<String>> validationHandler(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail("[ERROR: Request/Validation] " + message));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<String>> runtimeExceptionHandler(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.fail("[ERROR: ?/?] " + e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> globalHandler(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.fail("[ERROR: ?/?] " + e.getMessage()));
    }
}
