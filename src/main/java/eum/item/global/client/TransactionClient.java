package eum.item.global.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionClient {

    private final RestTemplate restTemplate;

    @Value("${transaction.service.url}")
    private String transactionServiceUrl;

    public void spend(String userId, long amount, String description) {
        String url = transactionServiceUrl + "/transactions/spend";

        Map<String, Object> body = Map.of(
                "userId", userId,
                "amount", amount,
                "description", description
        );

        try {
            ResponseEntity<Void> response = restTemplate.postForEntity(url, body, Void.class);
            if (!response.getStatusCode().is2xxSuccessful()) {
                log.error("Transaction spend failed for userId={}, amount={}, status={}", userId, amount, response.getStatusCode());
                throw new RuntimeException("Transaction spend failed: " + response.getStatusCode());
            }
            log.info("Transaction spend succeeded for userId={}, amount={}", userId, amount);
        } catch (Exception e) {
            log.error("Transaction service call failed for userId={}, amount={}: {}", userId, amount, e.getMessage());
            throw new RuntimeException("Failed to process payment: " + e.getMessage(), e);
        }
    }
}
