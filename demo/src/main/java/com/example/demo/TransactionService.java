package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Service
public class TransactionService {
    private final WebClient webClient;

    public TransactionService(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://localhost:8000").build();
    }

    public Transaction analyzeWithAI(Transaction tx) {
        Map<String, Object> aiResult = webClient.post()
            .uri("/predict")
            .bodyValue(tx)
            .retrieve()
            .bodyToMono(Map.class)
            .block(); // Blocks until Python responds

        // Update the Java object with Python's AI results
        tx.setFraud((boolean) aiResult.get("isFraud"));
        tx.setWarningMessage((String) aiResult.get("ai_analysis"));
        return tx;
    }
}