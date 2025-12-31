**RAG Document RAG Chunking Service**
This Spring Boot service is part of the RAG (Retrieval-Augmented Generation) pipeline, 
focused on splitting text into clean, manageable chunks for downstream retrieval and AI processing.

**Pipeline Steps**
STEP-1: OCR → Extract text from documents/images
STEP-2: Text Preprocessing → Clean and normalize text
 STEP-3: Chunking → Split text into chunks with index + content

**Chunking Features**
Splits the text into chunks of max 1000 characters (configurable)
Adds 200-character overlap between chunks to maintain context
Returns a JSON array with:

**PostMan Test URL**
Post http://localhost:8080/api/rag/upload

**OUTPUT** 
[
  {
    "index": 0,
    "content": "Mohana Gowda is a senior software engineer..."
  },
  {
    "index": 1,
    "content": "...learning Retrieval Augmented Generation..."
  }
]

**Author**
Mohana
Senior Java & Microservices Engineer
Exploring AI, RAG, and LLM integration with Spring Boot
