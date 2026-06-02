package eum.item.domain.lootbox.application.exception;

public class LootBoxNotFoundException extends RuntimeException {
    public LootBoxNotFoundException(String message) {
        super(message);
    }
}
