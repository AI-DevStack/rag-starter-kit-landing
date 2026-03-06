# Pricing & Packages

## Package Comparison

| Feature | Basic $149 | Premium $299 |
|---------|:----------:|:------------:|
| **rag-core module** | YES | YES |
| **rag-integrations module** | YES | YES |
| OpenAI embeddings + chat | YES | YES |
| LangChain4j (local models) | YES | YES |
| PGVector store | YES | YES |
| ChromaDB store | YES | YES |
| Pinecone store | YES | YES |
| PDF + DOCX extraction | YES | YES |
| 3 chunking strategies | YES | YES |
| All port interfaces | YES | YES |
| Code examples | YES | YES |
| Integration guide | YES | YES |
| **rag-api module (REST API)** | NO | YES |
| **rag-migrations (Flyway)** | NO | YES |
| JWT authentication | NO | YES |
| Swagger / OpenAPI UI | NO | YES |
| SSE streaming endpoint | NO | YES |
| Docker & Docker Compose | NO | YES |
| Deployment guide (AWS) | NO | YES |
| Deployment guide (Azure) | NO | YES |
| Deployment guide (Render) | NO | YES |
| Production best practices | NO | YES |
| **Email support** | 30 days | 90 days |
| **Free updates** | 6 months | 1 year |
| **Commercial license** | YES | YES |
| **Money-back guarantee** | 30 days | 30 days |
| **Price** | **$149** | **$299** |

---

## Basic Package — $149

### What You Get

The `rag-core` and `rag-integrations` modules as a Maven dependency you drop into any existing Spring Boot project.

**Perfect if you already have:**
- An existing Spring Boot application
- Your own REST layer / controllers
- Your own auth system
- Your own deployment pipeline

**You provide:** your application shell
**We provide:** the entire RAG engine

### Integration in 3 Steps

**Step 1: Add to pom.xml**
```xml
<dependency>
    <groupId>com.mitesh.rag</groupId>
    <artifactId>rag-core</artifactId>
    <version>1.0.0</version>
</dependency>
<dependency>
    <groupId>com.mitesh.rag</groupId>
    <artifactId>rag-integrations</artifactId>
    <version>1.0.0</version>
</dependency>
```

**Step 2: Set profile**
```properties
spring.profiles.active=openai,pgvector
spring.ai.openai.api-key=${OPENAI_API_KEY}
```

**Step 3: Autowire and use**
```java
@Autowired private DocumentService documentService;
@Autowired private RAGService ragService;
```

---

## Premium Package — $299

### What You Get

Everything in Basic, plus the complete `rag-api` Spring Boot application — ready to deploy as a standalone microservice.

**Perfect if you want:**
- A standalone RAG microservice running in minutes
- A REST API you can call from any language/frontend
- Production-ready auth + docs out of the box
- To skip all infrastructure setup

**You provide:** a server to run it on
**We provide:** the complete running application

### Up and Running in 5 Minutes

```bash
# 1. Start database
docker-compose up -d

# 2. Set environment
cp .env.example .env
# Edit .env with your OpenAI API key

# 3. Run
mvn spring-boot:run -pl rag-api

# 4. Open Swagger
open http://localhost:8080/swagger-ui.html
```

---

## ROI Calculator

| Activity | Time Without Kit | Time With Kit |
|----------|:----------------:|:-------------:|
| Design RAG architecture | 1 week | 0 |
| Implement chunking service | 3 days | 0 |
| Implement embedding pipeline | 2 days | 0 |
| Implement vector store adapter | 3 days | 0 |
| Implement RAG query pipeline | 2 days | 0 |
| REST API + auth setup | 1 week | 0 |
| DB migrations + Docker | 2 days | 0 |
| Testing + debugging | 1 week | 0 |
| **Total** | **~5-6 weeks** | **Hours** |

At $100/hour developer rate, 6 weeks = **$24,000**.
The kit costs **$299**. ROI: **80x**.

---

## Frequently Asked Questions

### Is there a free trial?
No free trial, but the [demo code](../demo/) and [examples](../examples/) show the exact API you'll be working with.

### Do you offer team licenses?
The standard license covers one company (unlimited developers, unlimited projects). Contact us for custom enterprise pricing.

### Do you offer refunds?
Yes. 30-day money-back guarantee, no questions asked. Email aidevstack.dev@gmail.com.

### Can I upgrade from Basic to Premium later?
Yes. Pay the $150 difference and get Premium access.

### Are there recurring fees?
No. One-time payment. Updates are free for the support period (6 or 12 months), then optional at $49/year.

---

## Purchase

**Basic - $149**
[Purchase Basic](mailto:aidevstack.dev@gmail.com?subject=Purchase%20Basic%20Package%20-%20%24149)

**Premium - $299**
[Purchase Premium](mailto:aidevstack.dev@gmail.com?subject=Purchase%20Premium%20Package%20-%20%24299)

Questions? [Contact Sales](mailto:aidevstack.dev@gmail.com)
