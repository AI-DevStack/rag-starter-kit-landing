# Demo Code

This folder contains **actual source code** from the RAG Starter Kit product.

These are the real model classes and port interfaces from `rag-core` — unchanged.

## What's Here

### models/
| File | Description |
|------|-------------|
| `Chunk.java` | Represents a chunked segment of a document. Contains the text content, embedding vector, document ID, position metadata, and similarity score from search results. |
| `DocumentMeta.java` | Tracks metadata about an ingested document: filename, content type, size, author, ingestion timestamp, chunk count, and processing status. |
| `RAGResponse.java` | The full response from a RAG query: the answer text, source chunks used, model name, token usage, processing time, and optional confidence score. |

### ports/
| File | Description |
|------|-------------|
| `EmbeddingProvider.java` | Interface for embedding providers. Implementations: `OpenAIEmbeddingProvider` (openai profile), `Lc4jEmbeddingProvider` (langchain4j profile). |
| `ChatProvider.java` | Interface for LLM chat providers. Supports single prompt, system+user message, template variables, detailed response, and token streaming. |
| `VectorStore.java` | Interface for vector store backends. Supports add, similarity search (with threshold), text search fallback, delete, and retrieval by document ID. |

## What's NOT Here

The service implementations (`DocumentService`, `RAGService`, `ChunkingService`) and
adapter implementations (`PgVectorStore`, `OpenAIEmbeddingProvider`, etc.) are in the
paid packages.

These interfaces show you exactly what the API looks like and what you're buying.

## Using These Interfaces

In your own code (after purchasing the full package):

```java
// All three are auto-configured by Spring profiles
@Autowired EmbeddingProvider embeddingProvider;
@Autowired VectorStore vectorStore;
@Autowired ChatProvider chatProvider;

// Or use the high-level services
@Autowired DocumentService documentService;
@Autowired RAGService ragService;
```

## Purchase

- **Basic ($149)**: Get all models, ports, services, and integrations
- **Premium ($299)**: Everything + REST API + DB migrations + deployment guides

[How to Purchase](../docs/HOW_TO_PURCHASE.md)
