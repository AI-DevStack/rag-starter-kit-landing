package com.mitesh.rag.core.ports;

import java.util.List;

/**
 * Port interface for embedding providers.
 * Implementations (adapters) provide concrete embedding generation
 * using services like OpenAI, LangChain4j, etc.
 * This is a primary port in the hexagonal architecture.
 */
public interface EmbeddingProvider {

    /**
     * Generate an embedding vector for the given text.
     *
     * @param text the input text to embed
     * @return float array representing the embedding vector
     */
    float[] embed(String text);

    /**
     * Generate embedding vectors for a batch of texts.
     *
     * @param texts list of input texts to embed
     * @return list of float arrays, one per input text
     */
    List<float[]> embedBatch(List<String> texts);

    /**
     * Get the dimension size of embeddings produced by this provider.
     *
     * @return the number of dimensions in the embedding vector
     */
    int getDimension();

    /**
     * Get the name of this embedding provider.
     *
     * @return provider name (e.g., "openai", "langchain4j")
     */
    String getProviderName();

    /**
     * Get the model name used for embedding generation.
     *
     * @return model name (e.g., "text-embedding-ada-002")
     */
    String getModel();
}
