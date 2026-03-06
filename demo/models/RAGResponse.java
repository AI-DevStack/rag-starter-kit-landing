package com.mitesh.rag.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RAGResponse {

    private String answer;
    private List<Chunk> sourceChunks;
    private String model;
    private Long processingTimeMs;
    private Integer promptTokens;
    private Integer completionTokens;
    private Integer totalTokens;
    private Double confidence;
    private String[] warnings;
}
