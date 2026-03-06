package examples;

import com.mitesh.rag.core.model.Chunk;
import com.mitesh.rag.core.model.RAGResponse;
import com.mitesh.rag.core.ports.EmbeddingProvider;
import com.mitesh.rag.core.ports.VectorStore;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * CustomProviderExample: How to plug in your own embedding or vector store.
 *
 * The entire RAG pipeline is built on interfaces (ports).
 * You can swap any component without touching the core services.
 *
 * This example shows a custom EmbeddingProvider and VectorStore.
 * Activate with: spring.profiles.active=myembedding,myvectorstore
 */

// -------------------------------------------------------
// Custom Embedding Provider
// -------------------------------------------------------
// Activate with: spring.profiles.active=myembedding,...
@Component
@Profile("myembedding")
class MyEmbeddingProvider implements EmbeddingProvider {

    @Override
    public float[] embed(String text) {
        // Call your embedding service here.
        // Example: Cohere, Voyage AI, a local ONNX model, etc.
        return callMyEmbeddingService(text);
    }

    @Override
    public List<float[]> embedBatch(List<String> texts) {
        // Batch embedding — more efficient for ingestion
        List<float[]> results = new ArrayList<>();
        for (String text : texts) {
            results.add(callMyEmbeddingService(text));
        }
        return results;
    }

    @Override
    public int getDimension() {
        return 768; // depends on your model
    }

    @Override
    public String getProviderName() {
        return "myembedding";
    }

    @Override
    public String getModel() {
        return "my-custom-model-v1";
    }

    private float[] callMyEmbeddingService(String text) {
        // Your implementation here
        return new float[768];
    }
}

// -------------------------------------------------------
// Custom Vector Store
// -------------------------------------------------------
// Activate with: spring.profiles.active=...,myvectorstore
@Component
@Profile("myvectorstore")
class MyVectorStore implements VectorStore {

    @Override
    public String addChunk(Chunk chunk) {
        // Store chunk.getEmbedding() and chunk.getContent() in your DB
        return chunk.getId();
    }

    @Override
    public List<String> addChunks(List<Chunk> chunks) {
        List<String> ids = new ArrayList<>();
        for (Chunk chunk : chunks) {
            ids.add(addChunk(chunk));
        }
        return ids;
    }

    @Override
    public List<Chunk> similaritySearch(float[] queryEmbedding, int topK) {
        return similaritySearch(queryEmbedding, topK, 0.0);
    }

    @Override
    public List<Chunk> similaritySearch(float[] queryEmbedding, int topK, double threshold) {
        // Run ANN search in your vector store
        // Return chunks with similarityScore populated
        return List.of();
    }

    @Override
    public List<Chunk> searchByText(String queryText, int topK) {
        // Optional: full-text fallback search
        return List.of();
    }

    @Override
    public boolean deleteChunk(String chunkId) {
        return true;
    }

    @Override
    public int deleteByDocumentId(String documentId) {
        return 0;
    }

    @Override
    public int deleteAll() {
        return 0;
    }

    @Override
    public Chunk getChunk(String chunkId) {
        return null;
    }

    @Override
    public List<Chunk> getChunksByDocumentId(String documentId) {
        return List.of();
    }

    @Override
    public String getStoreName() {
        return "myvectorstore";
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}

/**
 * Summary: To add a custom provider:
 *
 *   1. Implement EmbeddingProvider, ChatProvider, or VectorStore
 *   2. Annotate with @Component @Profile("yourprofile")
 *   3. Set spring.profiles.active=yourprofile,...
 *
 * No changes to DocumentService, RAGService, or ChunkingService.
 * That's the power of hexagonal architecture.
 */
class CustomProviderExample {
    // This class is documentation only.
    // See MyEmbeddingProvider and MyVectorStore above for the actual examples.
}
