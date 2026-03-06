package examples;

import com.mitesh.rag.core.model.Chunk;
import com.mitesh.rag.core.model.RAGResponse;
import com.mitesh.rag.core.services.RAGService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * QueryExample: Different ways to query your RAG knowledge base.
 *
 * Demonstrates:
 *   - Simple query with defaults
 *   - Query with custom topK and similarity threshold
 *   - Query with a custom system prompt
 *   - Inspecting source chunks in the response
 */
@Service
public class QueryExample {

    @Autowired
    private RAGService ragService;

    // -------------------------------------------------------
    // 1. Simple query — uses defaults (topK=5, threshold=0.0)
    // -------------------------------------------------------
    public void simpleQuery() {
        RAGResponse response = ragService.query("What is hexagonal architecture?");

        System.out.println("Answer: " + response.getAnswer());
        System.out.println("Model:  " + response.getModel());
        System.out.println("Time:   " + response.getProcessingTimeMs() + "ms");
    }

    // -------------------------------------------------------
    // 2. Query with custom retrieval settings
    // -------------------------------------------------------
    public void queryWithRetrievalSettings() {
        int topK = 10;               // retrieve up to 10 chunks
        double threshold = 0.75;     // only high-confidence results

        RAGResponse response = ragService.query(
                "Explain the difference between embeddings and tokens",
                topK,
                threshold
        );

        System.out.println("Answer:  " + response.getAnswer());
        System.out.println("Sources: " + response.getSourceChunks().size());
    }

    // -------------------------------------------------------
    // 3. Query with a domain-specific system prompt
    // -------------------------------------------------------
    public void queryWithCustomSystemPrompt() {
        String systemPrompt = """
                You are a senior Java developer assistant.
                Answer questions concisely with code examples where relevant.
                If the context doesn't contain enough information, say so clearly.
                """;

        RAGResponse response = ragService.queryWithCustomPrompt(
                "How do I configure Spring profiles?",
                systemPrompt,
                5
        );

        System.out.println("Answer: " + response.getAnswer());
    }

    // -------------------------------------------------------
    // 4. Inspect source chunks to see what context was used
    // -------------------------------------------------------
    public void queryAndInspectSources() {
        RAGResponse response = ragService.query("What databases are supported?");

        System.out.println("Answer: " + response.getAnswer());
        System.out.println("\nSource chunks used:");

        for (Chunk chunk : response.getSourceChunks()) {
            System.out.printf(
                    "  [%.3f] doc=%s chunk=%d/%d: %s%n",
                    chunk.getSimilarityScore(),
                    chunk.getDocumentId().substring(0, 8),
                    chunk.getChunkIndex() + 1,
                    chunk.getTotalChunks(),
                    chunk.getContent().substring(0, Math.min(80, chunk.getContent().length()))
            );
        }

        if (response.getTotalTokens() != null) {
            System.out.println("\nTokens used: " + response.getTotalTokens());
        }
    }
}
