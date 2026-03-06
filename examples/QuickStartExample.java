package examples;

import com.mitesh.rag.core.model.DocumentMeta;
import com.mitesh.rag.core.model.RAGResponse;
import com.mitesh.rag.core.services.DocumentService;
import com.mitesh.rag.core.services.RAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * QuickStart: The minimum code needed to use RAG Starter Kit.
 *
 * Prerequisites:
 *   1. Add rag-core and rag-integrations to your pom.xml
 *   2. Set spring.profiles.active=openai,pgvector
 *   3. Set spring.ai.openai.api-key=your-key
 *   4. Run PostgreSQL with pgvector extension
 *
 * That's it. Spring auto-configures the entire RAG pipeline.
 */
@Service
public class QuickStartExample {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private RAGService ragService;

    public void run() {

        // -------------------------------------------------------
        // Step 1: Ingest a document
        // -------------------------------------------------------
        String content = """
                Java 21 introduced virtual threads as a production feature (JEP 444).
                Virtual threads are lightweight threads managed by the JVM, not the OS.
                They enable high-throughput concurrent applications without blocking OS threads.
                Virtual threads are ideal for I/O-bound tasks like HTTP calls and database queries.
                """;

        DocumentMeta doc = documentService.ingestDocument(
                content,
                Map.of(
                        "filename", "java21-notes.txt",
                        "source", "quickstart-example"
                )
        );

        System.out.println("Ingested: " + doc.getFilename());
        System.out.println("Chunks:   " + doc.getChunkCount());
        System.out.println("Status:   " + doc.getStatus());
        System.out.println("ID:       " + doc.getId());

        // -------------------------------------------------------
        // Step 2: Query with RAG
        // -------------------------------------------------------
        RAGResponse response = ragService.query("What are virtual threads?");

        System.out.println("\nQuestion: What are virtual threads?");
        System.out.println("Answer:   " + response.getAnswer());
        System.out.println("Sources:  " + response.getSourceChunks().size() + " chunks");
        System.out.println("Model:    " + response.getModel());
        System.out.println("Time:     " + response.getProcessingTimeMs() + "ms");
    }
}
