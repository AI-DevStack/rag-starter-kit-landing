# Frequently Asked Questions

## General

### What is RAG?
RAG (Retrieval Augmented Generation) is a technique that gives LLMs access to your private documents. Instead of relying only on training data, the model retrieves relevant context from your knowledge base before generating an answer.

Example: upload your product documentation, then ask "How do I configure X?" — the LLM answers using your docs, not generic knowledge.

### What does this kit include?
A complete, production-ready RAG implementation in Java/Spring Boot. It handles:
- Document ingestion and chunking
- Vector embedding and storage
- Semantic similarity search
- Prompt construction and LLM querying
- REST API (Premium)

### What is NOT included?
- A hosted/cloud service (this is source code you self-host)
- Frontend / UI (bring your own)
- LLM API keys (you provide your own OpenAI key)
- Infrastructure (you run it on your servers)

---

## Technical

### What Java version is required?
Java 21. The code uses virtual threads and text blocks.

### What Spring Boot version?
Spring Boot 3.2.1

### Can I use it without OpenAI?
Yes. The `langchain4j` profile uses local models via Ollama (llama3, mistral, etc.) — completely free and runs offline.

### What vector databases are supported?
- **PGVector** — PostgreSQL extension. Easiest to self-host.
- **ChromaDB** — Open source vector DB
- **Pinecone** — Managed cloud vector DB

### Can I add my own vector store?
Yes. Implement the `VectorStore` interface, add `@Component @Profile("mystore")`, done. No other code changes.

### Can I add my own LLM?
Yes. Implement `EmbeddingProvider` and `ChatProvider`, add your profile. The core services don't care which LLM you use.

### Does it support streaming?
Yes. The Premium `rag-api` includes a `/api/v1/chat/stream` endpoint using Server-Sent Events.

### What document formats are supported?
- PDF (via Apache PDFBox)
- DOCX (via Apache POI)
- Plain text / TXT
- Any text you pass as a string

### How does chunking work?
Three strategies:
- **SENTENCE_BASED** (default): groups sentences into chunks of configurable size
- **FIXED_SIZE**: splits by character count with word-boundary awareness
- **PARAGRAPH_BASED**: splits on double newlines

All support configurable overlap to preserve context across chunk boundaries.

### Is it thread-safe?
Yes. All services are Spring singletons with no mutable shared state. Virtual threads are used for streaming.

### Can I use it with a non-Spring application?
The `rag-core` module has Spring annotations, but Spring is a compile dependency only for DI. You could adapt it with minor changes. Reach out if you need a non-Spring version.

---

## Purchase

### How do I purchase?
Email aidevstack.dev@gmail.com with:
- Package (Basic/Premium)
- Your GitHub username
- Payment preference

### What payment methods are accepted?
- Credit/Debit Card (Stripe)
- PayPal
- Bank Transfer
- Cryptocurrency (Bitcoin, Ethereum)

### How quickly do I get access?
Usually within a few hours of payment confirmation. Maximum 24 hours.

### Can I upgrade from Basic to Premium?
Yes. Pay the $150 difference and we'll grant Premium access.

### Do you offer refunds?
Yes. 30-day money-back guarantee. Email aidevstack.dev@gmail.com — no questions asked.

### Is there a team or enterprise license?
The standard license covers one company (all developers, all projects). Contact us for custom enterprise agreements.

### Can I share the code with my team?
Yes, within your organization. You cannot share access with people outside your company or post the code publicly.

---

## After Purchase

### How do I get the code?
You'll receive a GitHub repository invitation. Accept it and clone the private repo.

### How do updates work?
- Basic: free updates for 6 months
- Premium: free updates for 1 year
- After period: $49/year for continued updates (optional)
- Security patches: free forever

### What does "email support" mean?
You can email aidevstack.dev@gmail.com with technical questions. Response within 24-48 hours.

### What if I need more support?
Extended support packages are available. Contact us for pricing.

### Do I need to credit you in my app?
No. The commercial license allows use in proprietary applications without attribution.

---

## Contact

**Sales**: aidevstack.dev@gmail.com
**Support**: aidevstack.dev@gmail.com
**GitHub Discussions**: [Ask a question](../../discussions)
