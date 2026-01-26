package com.semantic_cache.semantic_cache.controller;

import com.semantic_cache.semantic_cache.service.SemanticCacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prompts")
@RequiredArgsConstructor
public class SemanticCacheController {

    private final SemanticCacheService semanticCacheService;

    @PostMapping
    public ResponseEntity<String> getResponse(@RequestBody String prompt){
        return ResponseEntity.ok(semanticCacheService.getAnswer(prompt));
    }
}
