# AI-Powered-Advisor

A comprehensive RAG (Retrieval-Augmented Generation) implementation suite for AI-powered advisor applications. This workspace contains multiple Spring Boot projects demonstrating different approaches to building intelligent advisory systems using vector stores and large language models.

---

## 📋 Project Overview

This repository demonstrates enterprise-level RAG implementations with Spring AI, combining document retrieval, vector embeddings, and AI-powered responses to build intelligent advisory systems.

**Key Features:**
- Vector-based document retrieval and similarity search
- Multi-model LLM support (OpenAI, Google GenAI)
- REST API endpoints for chat and RAG interactions
- Document ingestion and embedding pipelines
- Prompt template management

---

## 📁 Internal Projects

### 1. **Agentic-RAG** (Agent-Based RAG System)

**Location:** `Agentic-RAG/`

**Description:**
Advanced RAG implementation using Spring AI advisors for intelligent document retrieval and generation. This project demonstrates agentic patterns for handling complex advisory queries.

**Key Components:**
- **RagController** (`controller/RagController.java`): REST endpoint for RAG queries
  - `POST /ai/rag`: Submit message for RAG-based generation
  
- **RagService** (`service/RagService.java`): Core RAG logic
  - Performs similarity search on vector store
  - Retrieves top-K similar documents (default: 4)
  - Generates responses using system prompt templates
  - Integrates with ChatClient for LLM interactions

- **DocumentLoader** (`service/DocumentLoader.java`): Document management utilities

- **AdvisoryBeans** (`config/AdvisoryBeans.java`): Spring bean configuration for advisors and AI components

**Technologies:**
- Spring Boot 3.5.15
- Spring AI 1.1.6 (advisors, vector store)
- Google GenAI & OpenAI model starters
- LM Studio (local LLM execution)
- Java 21

**LLM Support:**
- **Cloud-based Models**: OpenAI (GPT-4, GPT-3.5), Google GenAI (Gemini)
- **Local Models**: LM Studio integration for running open-source LLMs locally
  - Download and run models directly on your computer
  - No API keys required for local models
  - Privacy-first approach for sensitive data

**Project Structure:**
```
Agentic-RAG/
├── src/main/java/com/agentic/advisor/
│   ├── AgenticRagApplication.java
│   ├── config/AdvisoryBeans.java
│   ├── controller/RagController.java
│   └── service/
│       ├── DocumentLoader.java
│       └── RagService.java
├── src/main/resources/
│   ├── application.yaml
│   └── prompts/rag-prompt.md
└── pom.xml
```

**API Endpoints:**
```
POST /ai/rag
Content-Type: application/json
Body: { "message": "your query" }
```

---

### 2. **RAG-implementation** (Document-Injected RAG)

**Location:** `RAG-implementation/`

**Description:**
Specialized RAG implementation focused on document injection and content summarization. This project loads external documents (PDF/other formats) into a vector store and provides query capabilities.

**Key Components:**
- **ChatController** (`controller/ChatController.java`): REST endpoint for advisor queries
  - `GET /`: Returns AI-generated summary of stored content
  
- **InjectionService** (`service/InjectionService.java`): Document pipeline
  - Loads PDF/document files on application startup (CommandLineRunner)
  - Uses TikaDocumentReader for multi-format document parsing
  - Applies TokenTextSplitter for intelligent text chunking
  - Stores embeddings in VectorStore

**Technologies:**
- Spring Boot 3.5.15
- Spring AI 1.1.6 (vector store, Tika reader, text splitter)
- Google GenAI & OpenAI model starters
- Apache Tika (document processing)
- Java 21
- Docker Compose support

**Project Structure:**
```
RAG-implementation/
├── src/main/java/com/financial/advisor/
│   ├── RagImplementationApplication.java
│   ├── controller/ChatController.java
│   └── service/InjectionService.java
├── src/main/resources/
│   ├── application.yaml
│   └── docs/uni-report.pdf
├── compose.yaml
└── pom.xml
```

**API Endpoints:**
```
GET /
Response: AI-generated summary of injected documents
```

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Maven 3.8+
- API Keys for LLM providers:
  - OpenAI API Key (for GPT models)
  - Google GenAI API Key (for Gemini models)

### Building

#### Build Agentic-RAG
```bash
cd Agentic-RAG
./mvnw clean package
```

#### Build RAG-implementation
```bash
cd RAG-implementation
./mvnw clean package
```

### Running

#### Run Agentic-RAG
```bash
cd Agentic-RAG
./mvnw spring-boot:run
```
Server starts on `http://localhost:8080`

#### Run RAG-implementation
```bash
cd RAG-implementation
./mvnw spring-boot:run
```
Server starts on `http://localhost:8080` (or configured port)

#### Using Docker Compose (RAG-implementation)
```bash
cd RAG-implementation
docker-compose up -d
```

---

## 🛠️ Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Framework | Spring Boot | 3.5.15 |
| AI Integration | Spring AI | 1.1.6 |
| Vector Store | Spring AI Vector Store | 1.1.6 |
| LLM Models | OpenAI, Google GenAI | Latest |
| Document Processing | Apache Tika | Included via Spring AI |
| Text Splitting | TokenTextSplitter | Spring AI 1.1.6 |
| Java Version | OpenJDK | 21+ |
| Build Tool | Maven | 3.8+ |

---

## 📝 Configuration

Both projects use `application.yaml` for configuration. Agentic-RAG supports multiple LLM backends:

**Cloud-based LLM Configuration:**
```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
    google:
      genai:
        api-key: ${GOOGLE_GENAI_API_KEY}
```

**Local LLM Configuration (LM Studio):**
```yaml
spring:
  ai:
    ollama:
      base-url: http://localhost:11434
      model: mistral  # or any model downloaded in LM Studio
```

Set environment variables or configure in `application.yaml` for LLM API keys and local model connections.

### LM Studio Setup Guide

1. **Download LM Studio**: Visit [lmstudio.ai](https://lmstudio.ai) and download the application
2. **Download a Model**: Use LM Studio's model browser to select and download open-source LLMs (Mistral, Llama 2, etc.)
3. **Start Local Server**: Launch the LM Studio local inference server (typically runs on `http://localhost:11434`)
4. **Configure Agentic-RAG**: Update `application.yaml` to point to your local server
5. **Run Application**: Start Agentic-RAG, which will now use your local LLM instead of cloud APIs

**Benefits of LM Studio Integration:**
- 🔒 **Privacy**: All processing happens locally - no data sent to external APIs
- 💰 **Cost-effective**: No API costs for LLM inference
- ⚡ **Low Latency**: Faster response times with local processing
- 🔌 **Offline Capability**: Works without internet connection
- 🎛️ **Full Control**: Customize and fine-tune models locally

---

## 📚 Key Concepts

- **RAG (Retrieval-Augmented Generation)**: Combines document retrieval with generative AI for contextually accurate responses
- **Vector Store**: Stores document embeddings for similarity-based search
- **Document Embedding**: Converts text to numerical vectors using LLM encoders
- **Similarity Search**: Finds the most relevant documents based on semantic similarity
- **System Prompts**: Template-based prompts that guide LLM responses

---

## 📦 Dependencies Summary

**Common Dependencies:**
- Spring Boot Starter Web
- Spring AI Advisors Vector Store
- Spring AI Model Starters (OpenAI, Google GenAI)

**RAG-implementation Additional:**
- Spring AI Tika Document Reader (PDF/document parsing)

---

## 📄 License & References

See individual project READMEs in respective folders for additional details.
