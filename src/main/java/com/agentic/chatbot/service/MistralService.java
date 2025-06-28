package com.agentic.chatbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class MistralService {

    private final WebClient webClient;

    public MistralService(@Value("${ollama.api.url}") String ollamaUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(ollamaUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    /**
     * Envoie le prompt à Ollama/Mistral et renvoie la réponse textuelle.
     */
    public Mono<String> processPrompt(String userInput) {
        Map<String, Object> requestBody = Map.of(
                "model", "mistral",
                "prompt", userInput,
                "stream", false
        );

        return webClient.post()
                .uri("/api/generate")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .map(map -> map.getOrDefault("response", "[❌] Réponse vide").toString())
                .onErrorReturn("[❌] Erreur Mistral/Ollama") ;
    }
}
