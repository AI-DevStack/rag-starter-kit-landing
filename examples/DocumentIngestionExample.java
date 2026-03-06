package examples;

import com.mitesh.rag.core.model.Chunk;
import com.mitesh.rag.core.model.DocumentMeta;
import com.mitesh.rag.core.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * DocumentIngestionExample: Various ways to ingest documents.
 *
 * Demonstrates:
 *   - Ingest plain text with metadata
 *   - Ingest a text file from disk
 *   - Ingest multiple documents in batch
 *   - Delete a document
 *   - Browse stored chunks
 */
@Service
public class DocumentIngestionExample {

    @Autowired
    private DocumentService documentService;

    // -------------------------------------------------------
    // 1. Ingest plain text with rich metadata
    // -------------------------------------------------------
    public DocumentMeta ingestTextWithMetadata() {
        String content = "Spring Boot 3 requires Java 17 as a minimum version...";

        return documentService.ingestDocument(content, Map.of(
                "filename",    "spring-boot-3-notes.txt",
                "contentType", "text/plain",
                "source",      "internal-wiki",
                "author",      "platform-team",
                "tags",        "spring,java,backend",
                "version",     "3.2.1"
        ));
    }

    // -------------------------------------------------------
    // 2. Ingest a file from disk
    // -------------------------------------------------------
    public DocumentMeta ingestFileFromDisk(Path filePath) throws Exception {
        String content = Files.readString(filePath);
        String filename = filePath.getFileName().toString();

        return documentService.ingestDocument(content, Map.of(
                "filename",    filename,
                "contentType", "text/plain",
                "source",      "filesystem",
                "path",        filePath.toString()
        ));
    }

    // -------------------------------------------------------
    // 3. Ingest multiple documents
    // -------------------------------------------------------
    public List<DocumentMeta> ingestBatch() {
        Map<String, Map<String, Object>> docs = Map.of(
                "Document one content about microservices architecture...",
                Map.of("filename", "microservices.txt", "source", "docs"),

                "Document two content about event-driven systems...",
                Map.of("filename", "event-driven.txt", "source", "docs"),

                "Document three content about database design...",
                Map.of("filename", "database-design.txt", "source", "docs")
        );

        return documentService.ingestDocuments(docs);
    }

    // -------------------------------------------------------
    // 4. Delete a document and all its chunks
    // -------------------------------------------------------
    public void deleteDocument(String documentId) {
        int deletedChunks = documentService.deleteDocument(documentId);
        System.out.println("Deleted " + deletedChunks + " chunks for document " + documentId);
    }

    // -------------------------------------------------------
    // 5. Browse the chunks of a stored document
    // -------------------------------------------------------
    public void browseChunks(String documentId) {
        List<Chunk> chunks = documentService.getDocumentChunks(documentId);
        System.out.println("Document " + documentId + " has " + chunks.size() + " chunks:");

        for (Chunk chunk : chunks) {
            System.out.printf(
                    "  [%d/%d] id=%s len=%d%n",
                    chunk.getChunkIndex() + 1,
                    chunk.getTotalChunks(),
                    chunk.getId(),
                    chunk.getContent().length()
            );
        }
    }
}
