package com.agentic.chatbot.controller;

import com.agentic.chatbot.service.MistralService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping(path = "/api/chat", 
                consumes = MediaType.APPLICATION_JSON_VALUE, 
                produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin(origins = "*")
public class McpController {

    private final MistralService mistralService;

    public McpController(MistralService mistralService) {
        this.mistralService = mistralService;
    }

    @PostMapping
    public Mono<ResponseEntity<Map<String, String>>> chat(@RequestBody Map<String, String> payload) {
        String userInput = payload.getOrDefault("userInput", "");
        return mistralService.processPrompt(userInput)
                .map(resp -> ResponseEntity.ok(Map.of("response", resp)))
                .onErrorReturn(ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Erreur de traitement")));
    }
}
