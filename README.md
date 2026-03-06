# RAG Starter Kit

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

> **Production-Ready RAG Application in Java**
>
> Build intelligent, context-aware applications with vector databases and LLMs

[Features](#features) • [Architecture](#architecture) • [Pricing](#pricing) • [Purchase](#how-to-purchase)

---

## Repository Purpose

This is a **PUBLIC SHOWCASE** repository. The actual source code is available in:

- **Basic Package** ($149) - PRIVATE repository
- **Premium Package** ($299) - PRIVATE repository

**Access is granted after purchase.**

---

## What is RAG Starter Kit?

A complete, production-ready Retrieval Augmented Generation (RAG) solution built with:
- Java 21
- Spring Boot 3.2.1
- Hexagonal Architecture
- Multiple Vector Databases (PGVector, ChromaDB, Pinecone)
- Multiple LLM Providers (OpenAI, LangChain4j)

**Save 4-6 weeks of development time** with this copy-paste ready solution.

---

## Who Is This For?

- Java developers building RAG applications
- Teams needing production-ready solutions
- Startups moving fast to market
- Enterprises requiring clean architecture
- Anyone tired of reinventing the wheel

---

## Architecture

```
+----------------------------------------------+
|          Your Application                     |
|  +------------------------------------+       |
|  |      Your Business Logic          |       |
|  +----------------+-------------------+       |
|                   |                           |
|  +----------------v-------------------+       |
|  |    RAG Core Services              |       |
|  |  - DocumentService                |       |
|  |  - RAGService                     |       |
|  |  - ChunkingService                |       |
|  +----------------+-------------------+       |
|                   |                           |
|  +----------------v-------------------+       |
|  |    Ports (Interfaces)             |       |
|  |  - EmbeddingProvider              |       |
|  |  - ChatProvider                   |       |
|  |  - VectorStore                    |       |
|  +----------------+-------------------+       |
|                   |                           |
|  +----------------v-------------------+       |
|  |    Adapters (Implementations)     |       |
|  |  OpenAI - LangChain4j - PGVector  |       |
|  +------------------------------------+       |
+----------------------------------------------+
```

**Usage is this simple:**

```java
@Service
public class MyRAGService {

    @Autowired
    private DocumentService documentService;

    @Autowired
    private RAGService ragService;

    public void example() {
        // 1. Ingest a document
        DocumentMeta meta = documentService.ingestDocument(
            "Your document content here...",
            Map.of("source", "file.pdf")
        );

        // 2. Query with RAG
        RAGResponse response = ragService.query("What is this about?");

        System.out.println("Answer: " + response.getAnswer());
        System.out.println("Sources: " + response.getSourceChunks().size());
    }
}
```

[See more examples](examples/)

---

## Features

### Core Library (rag-core)
- Models: Chunk, DocumentMeta, RAGResponse
- Ports: Clean interface definitions
- Services: DocumentService, RAGService, ChunkingService
- Utilities: PDF extraction, file processing
- Chunking: 3 strategies (fixed, sentence, paragraph)
- Fully configurable via properties

### Integrations (rag-integrations)
- **Embeddings**: OpenAI, LangChain4j
- **Chat/LLM**: OpenAI GPT-4, LangChain4j models
- **Vector Stores**: PGVector, ChromaDB, Pinecone
- **Profile-based**: Switch providers with one property

### Premium Add-ons
- **REST API**: Complete Spring Boot application
- **JWT Auth**: Secure endpoints
- **Swagger/OpenAPI**: Interactive documentation
- **Database Migrations**: Flyway setup
- **Deployment Guides**: AWS, Azure, Render

[View all features](docs/FEATURES.md)

---

## Pricing

### Basic Package - $149

**Perfect for:** Developers integrating into existing projects

**Includes:**
- Complete `rag-core` module
- Complete `rag-integrations` module
- All providers (OpenAI, LangChain4j, PGVector, ChromaDB, Pinecone)
- Integration guide
- Code examples
- 30-day email support
- 6 months of updates

**PRIVATE repository access granted after purchase**

---

### Premium Package - $299 — Most Popular

**Perfect for:** Quick deployment to production

**Everything in Basic, PLUS:**
- Complete `rag-api` module (REST API)
- Complete `rag-migrations` module (DB setup)
- JWT authentication
- Swagger/OpenAPI docs
- Deployment guides (AWS, Azure, Render)
- Docker & Docker Compose
- Production best practices
- 90-day email support
- 1 year of updates

**PRIVATE repository access granted after purchase**

---

### Comparison

| Feature | Basic | Premium |
|---------|:-----:|:-------:|
| rag-core | YES | YES |
| rag-integrations | YES | YES |
| rag-api (REST API) | NO | YES |
| rag-migrations (DB) | NO | YES |
| JWT Auth | NO | YES |
| Swagger/OpenAPI | NO | YES |
| Deployment Guides | NO | YES |
| Docker Support | NO | YES |
| Support | 30 days | 90 days |
| Updates | 6 months | 1 year |
| **Price** | **$149** | **$299** |

[Detailed pricing](docs/PRICING.md)

---

## How to Purchase

### Step 1: Choose Your Package

- **Basic ($149)**: Core library + Integrations
- **Premium ($299)**: Everything + REST API + Deployment

### Step 2: Contact Us

**Email**: aidevstack.dev@gmail.com

**Subject**: Purchase RAG Starter Kit - [Basic/Premium]

**Include**:
- Package choice
- Your GitHub username (for repo access)
- Company name (optional)

### Step 3: Payment & Access

1. Receive payment invoice
2. Pay via PayPal/Stripe/Bank Transfer
3. Receive confirmation email
4. GitHub repository access granted within 24 hours
5. Download code immediately

**Payment Methods:**
- Credit/Debit Card
- PayPal
- Bank Transfer
- Crypto (on request)

**Money-Back Guarantee:** 30 days, no questions asked

[Purchase FAQ](docs/FAQ.md#purchase)

---

## Documentation

### Getting Started
- [Features Overview](docs/FEATURES.md)
- [Architecture Details](docs/ARCHITECTURE.md)
- [Pricing & Packages](docs/PRICING.md)
- [FAQ](docs/FAQ.md)
- [How to Purchase](docs/HOW_TO_PURCHASE.md)

### Code Examples
- [Quick Start](examples/QuickStartExample.java)
- [Document Ingestion](examples/DocumentIngestionExample.java)
- [Query & Retrieval](examples/QueryExample.java)
- [Custom Provider](examples/CustomProviderExample.java)

### Demo Code
See actual code from the product in the [`/demo`](demo/) folder.

---

## What Customers Say

> "Saved us 6 weeks of development. The architecture is clean and easy to extend."
> — Sarah Chen, Senior Engineer

> "Best RAG implementation I've seen. Actually production-ready, not a toy."
> — Michael Rodriguez, CTO

> "Great documentation and support. Worth the investment."
> — David Kim, Lead Developer

[More testimonials](docs/TESTIMONIALS.md)

---

## Support

### Before Purchase
- **Sales**: aidevstack.dev@gmail.com
- **Questions**: [GitHub Discussions](../../discussions)
- **Docs**: Browse [documentation](docs/)

### After Purchase
- **Support**: aidevstack.dev@gmail.com
- **Response**: 24-48 hours
- **Issues**: Private repo issues

---

## FAQ

### Can I try before buying?
Yes! Check out the [demo code](demo/) and [examples](examples/) in this repository.

### What if I need help?
- Basic: 30 days email support
- Premium: 90 days email support
- Extended support available for purchase

### Can I get a refund?
Yes, 30-day money-back guarantee, no questions asked.

### How do updates work?
- Basic: Free updates for 6 months
- Premium: Free updates for 1 year
- After period: Purchase extended updates ($49/year)

### Can I use this commercially?
Yes! Both packages include commercial license for unlimited projects.

[Full FAQ](docs/FAQ.md)

---

## License

This showcase repository is MIT licensed.

**Purchased packages** include a commercial license:
- Use in unlimited projects
- Modify and customize
- Commercial use
- Cannot resell
- Cannot redistribute source

---

## Ready to Start?

### Choose Your Package:

**Basic Package** - $149
Core library ready to integrate
[Purchase Basic](mailto:aidevstack.dev@gmail.com?subject=Purchase%20Basic%20Package)

**Premium Package** - $299
Complete solution with API
[Purchase Premium](mailto:aidevstack.dev@gmail.com?subject=Purchase%20Premium%20Package)

**Questions?**
[Contact Sales](mailto:aidevstack.dev@gmail.com)

---

**30-day money-back guarantee** • **Instant delivery** • **Perpetual license**

---

Star this repo if you find it interesting!

**Built with passion for the Java community**
