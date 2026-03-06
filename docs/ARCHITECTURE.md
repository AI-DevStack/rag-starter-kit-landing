# RAG Starter Kit — Architecture

## Overview

RAG Starter Kit is built on **Hexagonal Architecture** (also called Ports and Adapters). This means:

- The core business logic is completely isolated from infrastructure
- You can swap any provider (OpenAI → Ollama, PGVector → Pinecone) without touching business logic
- The code is highly testable — mock any port for unit tests
- The codebase is easy to extend — add a new vector store in one file

---

## Module Structure

```
rag-starter-kit/
├── rag-core/           # Core domain: models, ports, services
├── rag-integrations/   # Adapters: OpenAI, LangChain4j, PGVector, etc.
├── rag-api/            # Spring Boot REST application  [Premium]
└── rag-migrations/     # Flyway database migrations    [Premium]
```

### Dependency Direction

```
rag-api
  └── depends on rag-core + rag-integrations

rag-integrations
  └── depends on rag-core (implements its ports)

rag-core
  └── no dependencies on other modules (the domain)
```

This means **rag-core is a standalone library** — import it directly into any Spring Boot project.

---

## Hexagonal Architecture Diagram

```
+=========================================================+
|                    DOMAIN (rag-core)                    |
|                                                         |
|  +---------------------------------------------------+  |
|  |              Core Services                        |  |
|  |                                                   |  |
|  |  DocumentService   RAGService   ChunkingService   |  |
|  +-------------------+------+------------------------+  |
|                       |      |                          |
|  +--------------------v------v------------------------+  |
|  |              Port Interfaces                       |  |
|  |                                                    |  |
|  |  EmbeddingProvider   VectorStore   ChatProvider    |  |
|  +--------------------+------+------------------------+  |
|                        |      |                          |
+========================|======|==========================+
                         |      |
+========================|======|==========================+
|              ADAPTERS (rag-integrations)                 |
|                                                          |
|  +----------------------------------------------------+  |
|  |  OpenAIEmbeddingProvider  (profile: openai)        |  |
|  |  Lc4jEmbeddingProvider    (profile: langchain4j)   |  |
|  |                                                    |  |
|  |  OpenAIChatProvider       (profile: openai)        |  |
|  |  Lc4jChatProvider         (profile: langchain4j)   |  |
|  |                                                    |  |
|  |  PgVectorStore            (profile: pgvector)      |  |
|  |  ChromaStore              (profile: chromadb)      |  |
|  |  PineconeStore            (profile: pinecone)      |  |
|  +----------------------------------------------------+  |
+=========================================================+
```

---

## RAG Query Flow

```
User Question
     |
     v
[ChatController]
     |
     v
[RAGService.query()]
     |
     +---> [EmbeddingProvider.embed(question)]
     |              |
     |              v
     |         float[] queryVector
     |
     +---> [VectorStore.similaritySearch(vector, topK, threshold)]
     |              |
     |              v
     |         List<Chunk> relevantChunks
     |
     +---> Build prompt: system + context + question
     |
     +---> [ChatProvider.chatDetailed(prompt)]
     |              |
     |              v
     |         RAGResponse (answer + token usage)
     |
     v
Set sourceChunks + processingTimeMs on response
     |
     v
Return to Controller -> JSON response
```

---

## Document Ingestion Flow

```
File / Text Input
     |
     v
[DocumentController]
     |
     v  (PDF extraction if needed)
[DocumentService.ingestDocument(content, metadata)]
     |
     +---> [ChunkingService.chunkDocument()]
     |              |
     |              v
     |         List<Chunk> (no embeddings yet)
     |
     +---> [EmbeddingProvider.embedBatch(texts)]
     |              |
     |              v
     |         List<float[]> embeddings
     |
     +---> Attach embeddings to chunks
     |
     +---> [VectorStore.addChunks(chunks)]
     |
     v
Return DocumentMeta (id, filename, chunkCount, status)
```

---

## Profile System

Spring profiles control which implementations are loaded:

```
Embedding profile (pick one):
  openai       -> OpenAIEmbeddingProvider + OpenAIChatProvider
  langchain4j  -> Lc4jEmbeddingProvider  + Lc4jChatProvider

Vector store profile (pick one):
  pgvector  -> PgVectorStore
  chromadb  -> ChromaStore
  pinecone  -> PineconeStore
```

**Configuration:**
```properties
spring.profiles.active=openai,pgvector
```

Switching from PGVector to Pinecone is a one-line change.

---

## Adding Your Own Provider

Implement one interface, annotate with `@Component` + `@Profile("myprovider")`:

```java
@Component
@Profile("myprovider")
public class MyEmbeddingProvider implements EmbeddingProvider {

    @Override
    public float[] embed(String text) {
        // call your embedding service
    }

    @Override
    public List<float[]> embedBatch(List<String> texts) {
        // batch call
    }

    // ... other methods
}
```

Then activate: `spring.profiles.active=myprovider,pgvector`

No other code changes needed. That's the power of hexagonal architecture.

---

## Technology Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 21 |
| Framework | Spring Boot 3.2.1 |
| Build | Maven (multi-module) |
| AI SDK | Spring AI 1.0.0-M3 |
| Local Models | LangChain4j 0.26.1 |
| Vector DB | pgvector (PostgreSQL extension) |
| PDF Parsing | Apache PDFBox 3.0.1 |
| Word Docs | Apache POI 5.2.5 |
| Auth | JWT (jjwt 0.12.3) |
| API Docs | SpringDoc OpenAPI 2.3.0 |
| DB Migrations | Flyway 10.4.1 |
| Utilities | Lombok |
