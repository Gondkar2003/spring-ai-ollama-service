# Local GenAI & LLM Orchestration Service

A lightweight **Java 21 + Spring Boot 3.4 + Spring AI** backend service that integrates with a local **Ollama** instance (`llama3.2`) to serve LLM-generated responses with zero cloud API cost.

## Tech Stack

- **Java 21** & **Spring Boot 3.4.1** (Gradle)
- **Spring AI (`1.0.0-M5`)** with `spring-ai-ollama-spring-boot-starter`
- **Ollama** (`llama3.2`) running locally
- **Flexmark** for converting LLM Markdown output into clean HTML

## Architecture

- `ChatController`: Exposes the REST endpoint (`/chat`) and formats the rendered HTML response.
- `ChatService`: Encapsulates `ChatClient` prompt orchestration and Markdown-to-HTML conversion.
- `application.properties`: Configures Ollama base URL, model (`llama3.2`), and temperature (`0.7`).

## Prerequisites

1. **Java 21**
2. **Ollama** installed and running locally on port `11434`:
   ```bash
   ollama pull llama3.2
   ollama serve
   ```

## API Endpoint

| Method | Endpoint | Query Param | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/chat` | `prompt` | Routes the prompt to local Llama 3.2 via Spring AI and returns formatted HTML |

Example:
```text
http://localhost:8080/chat?prompt=Explain+Spring+Boot+microservices
```

## Running Locally

```bash
# Run tests
./gradlew test

# Start the application (runs on port 8080)
./gradlew bootRun
```
