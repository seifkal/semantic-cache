package com.semantic_cache.semantic_cache.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.*;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.ai.openai.OpenAiEmbeddingOptions;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmbeddingService {

    private final OpenAiEmbeddingModel embeddingModel;

    public EmbeddingResponse getSemanticVector(String prompt) {
        EmbeddingRequest request = new EmbeddingRequest(List.of(prompt), OpenAiEmbeddingOptions.builder().build());

        return embeddingModel.call(request);
    };
}
