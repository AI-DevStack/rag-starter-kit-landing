package com.mitesh.rag.core.ports;

import com.mitesh.rag.core.model.Chunk;

import java.util.List;

/**
 * Port interface for vector store providers.
 * Implementations (adapters) provide concrete vector storage and similarity search
 * using backends like PGVector, ChromaDB, Pinecone, etc.
 * This is a secondary port in the hexagonal architecture.
 */
public interface VectorStore {

    /**
     * Add a single chunk (with embedding) to the vector store.
     *
     * @param chunk the chunk to store
     * @return the assigned ID of the stored chunk
     */
    String addChunk(Chunk chunk);

    /**
     * Add multiple chunks (with embeddings) to the vector store.
     *
     * @param chunks the list of chunks to store
     * @return list of assigned IDs
     */
    List<String> addChunks(List<Chunk> chunks);

    /**
     * Find the top-K most similar chunks to the given query embedding.
     *
     * @param queryEmbedding the query vector
     * @param topK           number of results to return
     * @return list of similar chunks ordered by descending similarity
     */
    List<Chunk> similaritySearch(float[] queryEmbedding, int topK);

    /**
     * Find the top-K most similar chunks above a similarity threshold.
     *
     * @param queryEmbedding the query vector
     * @param topK           number of results to return
     * @param threshold      minimum similarity score (0.0 - 1.0)
     * @return list of similar chunks ordered by descending similarity
     */
    List<Chunk> similaritySearch(float[] queryEmbedding, int topK, double threshold);

    /**
     * Search by text (the store embeds the query internally if supported).
     *
     * @param queryText the query text
     * @param topK      number of results to return
     * @return list of similar chunks
     */
    List<Chunk> searchByText(String queryText, int topK);

    /**
     * Delete a single chunk by ID.
     *
     * @param chunkId the chunk ID to delete
     * @return true if deleted, false if not found
     */
    boolean deleteChunk(String chunkId);

    /**
     * Delete all chunks belonging to a document.
     *
     * @param documentId the document ID
     * @return number of chunks deleted
     */
    int deleteByDocumentId(String documentId);

    /**
     * Delete all chunks from the vector store.
     *
     * @return number of chunks deleted
     */
    int deleteAll();

    /**
     * Retrieve a single chunk by ID.
     *
     * @param chunkId the chunk ID
     * @return the chunk, or null if not found
     */
    Chunk getChunk(String chunkId);

    /**
     * Retrieve all chunks belonging to a document.
     *
     * @param documentId the document ID
     * @return list of chunks for the document
     */
    List<Chunk> getChunksByDocumentId(String documentId);

    /**
     * Get the name of this vector store.
     *
     * @return store name (e.g., "pgvector", "chromadb", "pinecone")
     */
    String getStoreName();

    /**
     * Check if this vector store is available and reachable.
     *
     * @return true if available
     */
    boolean isAvailable();
}
