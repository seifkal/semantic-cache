package com.semantic_cache.semantic_cache.service;

import com.semantic_cache.semantic_cache.repository.SemanticCacheRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SemanticCacheService {

    private final SemanticCacheRepository semanticCacheRepository;
    private final ChatClient chatClient;

    @Autowired
    public SemanticCacheService(ChatClient.Builder chatClientBuilder, SemanticCacheRepository repository){
        this.chatClient = chatClientBuilder.build();
        this.semanticCacheRepository = repository;
    }

    private String getResponse(String prompt){
        try{
            return this.chatClient.prompt(prompt).call().content();
        }
        catch (Exception e){
            System.out.println("Failed to get response from model " + e.getMessage());
            return null;
        }
    }

    public String getAnswer(String prompt){
        Optional<Document> result = semanticCacheRepository.findMatch(prompt);
        if(result.isPresent()){
            return result.get().getMetadata().get("answer").toString();
        }
        else {
            String response = getResponse(prompt);

            if(response != null){
                semanticCacheRepository.storeVector(prompt, response);
                return response;
            }
            else{
                return "Failed to get response from chat model";
            }
        }
    }
}
