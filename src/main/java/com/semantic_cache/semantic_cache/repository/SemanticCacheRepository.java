package com.semantic_cache.semantic_cache.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class SemanticCacheRepository {

    private final VectorStore vectorStore;

    @Value( "${app.similarity-threshold}")
    private double threshold;

    public void storeVector(String prompt, String answer){
        Document document = new Document(
                prompt,
                Map.of("answer", answer)
        );
        vectorStore.add(List.of(document));
    }

    public Optional<Document> findMatch(String prompt){
        List<Document> result = vectorStore.similaritySearch( SearchRequest
                .builder()
                .query(prompt)
                .topK(1)
                .similarityThreshold(threshold)
                .build());

        if (result.isEmpty()) {
            return Optional.empty();
        };

        return Optional.of(result.getFirst());
    }
}
