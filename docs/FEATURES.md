# RAG Starter Kit — Full Features List

## rag-core (Included in Basic + Premium)

### Models
| Class | Description |
|-------|-------------|
| `Chunk` | Represents a chunked segment of a document with embedding, metadata, and similarity score |
| `DocumentMeta` | Tracks document ingestion metadata: filename, size, status, chunk count, timestamps |
| `RAGResponse` | Full query response: answer text, source chunks, model name, token usage, processing time |

### Port Interfaces
| Interface | Description |
|-----------|-------------|
| `EmbeddingProvider` | Embed single text or batch; get dimension and model name |
| `ChatProvider` | Single prompt, system+user message, template variables, detailed response, streaming |
| `VectorStore` | Add chunks, similarity search (topK + threshold), delete by document, full-text fallback |

### Services
| Service | Description |
|---------|-------------|
| `DocumentService` | Full ingestion pipeline: chunk → batch embed → store; delete by document ID |
| `RAGService` | Query pipeline: embed question → similarity search → build prompt → call LLM → return with sources |
| `ChunkingService` | Three strategies with configurable chunk size, overlap, and minimum chunk size |

### Chunking Strategies
- **FIXED_SIZE**: Splits by character count, breaks at word boundaries, configurable overlap
- **SENTENCE_BASED** (default): Groups sentences up to chunk size, carries over overlap text
- **PARAGRAPH_BASED**: Groups paragraphs up to chunk size, natural document breaks

### Utilities
- `PdfTextExtractor`: Apache PDFBox-based PDF text extraction
- Word document support via Apache POI (DOCX)
- Plain text ingestion

### Configuration Properties
```properties
rag.chunking.enabled=true
rag.chunking.chunk-size=1000
rag.chunking.chunk-overlap=200
rag.chunking.strategy=SENTENCE_BASED
rag.chunking.min-chunk-size=100
rag.retrieval.top-k=5
rag.retrieval.similarity-threshold=0.0
```

---

## rag-integrations (Included in Basic + Premium)

### Embedding Providers
| Provider | Profile | Model | Dimensions |
|----------|---------|-------|-----------|
| `OpenAIEmbeddingProvider` | `openai` | text-embedding-ada-002 | 1536 |
| `Lc4jEmbeddingProvider` | `langchain4j` | all-MiniLM-L6-v2 (local) | 384 |

### Chat Providers
| Provider | Profile | Models |
|----------|---------|--------|
| `OpenAIChatProvider` | `openai` | gpt-4o, gpt-4o-mini, gpt-3.5-turbo |
| `Lc4jChatProvider` | `langchain4j` | Ollama local models (llama3, mistral, etc.) |

### Vector Stores
| Store | Profile | Description |
|-------|---------|-------------|
| `PgVectorStore` | `pgvector` | PostgreSQL + pgvector extension; cosine similarity; full-text fallback |
| `ChromaStore` | `chromadb` | ChromaDB HTTP client |
| `PineconeStore` | `pinecone` | Pinecone managed vector database |

### Profile-Based Switching
Switch the entire stack with a single property:
```properties
# Use OpenAI + PGVector
spring.profiles.active=openai,pgvector

# Use local models + ChromaDB
spring.profiles.active=langchain4j,chromadb

# Use OpenAI + Pinecone
spring.profiles.active=openai,pinecone
```

---

## rag-api (Premium Only)

### REST Endpoints
| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/v1/documents/upload` | Upload PDF, TXT, or DOCX file |
| `POST` | `/api/v1/documents/text` | Ingest raw text with metadata |
| `DELETE` | `/api/v1/documents/{id}` | Delete document and all its chunks |
| `GET` | `/api/v1/documents/{id}/chunks` | List chunks for a document |
| `POST` | `/api/v1/chat` | RAG query with full response + sources |
| `POST` | `/api/v1/chat/stream` | Server-Sent Events streaming response |
| `GET` | `/api/v1/health` | Health check (public, no auth) |

### Security
- JWT-based stateless authentication
- Bearer token filter on all protected routes
- Configurable secret and expiration
- Public paths: health, Swagger, actuator

### API Documentation
- Swagger UI at `/swagger-ui.html`
- OpenAPI 3.0 spec at `/v3/api-docs`
- All endpoints documented with operation summaries
- Security requirement annotations

### Chat Request Options
```json
{
  "question": "What is this document about?",
  "topK": 5,
  "similarityThreshold": 0.7,
  "systemPrompt": "You are a helpful assistant specializing in legal documents."
}
```

---

## rag-migrations (Premium Only)

### Flyway Migrations
| Version | Description |
|---------|-------------|
| `V1__enable_pgvector.sql` | Enables the pgvector PostgreSQL extension |
| `V2__create_embeddings_table.sql` | Creates the vector storage table with indexing |
| `V3__create_documents_table.sql` | Creates the document metadata tracking table |

---

## What's NOT Included (By Design)

These are intentionally left as extension points for your use case:

- User registration/management (bring your own auth system)
- Multi-tenancy (add tenant ID to chunk metadata)
- Document listing/pagination (add your own DB layer)
- Rate limiting (add Spring filters)
- Async ingestion queues (add Spring Events or messaging)

These are all easy to add on top of the clean hexagonal architecture.
