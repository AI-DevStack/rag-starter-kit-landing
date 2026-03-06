package com.mitesh.rag.core.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentMeta {

    private String id;
    private String filename;
    private String contentType;
    private Long size;
    private String source;
    private String author;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer chunkCount;
    private DocumentStatus status;
    private Map<String, Object> customMetadata;
    private String[] tags;

    public enum DocumentStatus {
        PROCESSING, COMPLETED, FAILED
    }
}
