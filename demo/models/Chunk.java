package com.mitesh.rag.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Chunk {

    private String id;
    private String content;
    private float[] embedding;
    private String documentId;
    private Integer chunkIndex;
    private Integer totalChunks;
    private Map<String, Object> metadata;
    private Double similarityScore;
}
