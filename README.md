# Agentic Chatbot — Backend

Spring Boot service behind an agentic chatbot. It exposes a chat endpoint, calls a
Mistral model served locally by Ollama, and reaches tools through an MCP controller.

Pairs with [Agentic_Chatbot-FrontEnd](https://github.com/Rochdi112/Agentic_Chatbot-FrontEnd),
the Angular interface.

## How it is put together

| Class | Role |
| --- | --- |
| `AgenticChatbotApplication` | Spring Boot entry point |
| `OllamaConfig` | Connection settings for the local Ollama runtime |
| `MistralService` | Builds prompts and calls the Mistral model |
| `McpController` | HTTP endpoints, and the bridge to MCP tools |

Running the model locally through Ollama keeps the conversation data on the machine,
with no call to an external model provider.

## Stack

- **Java 17** and **Spring Boot** (`spring-boot-starter-web`)
- **Maven** with the bundled wrapper
- **Ollama** serving **Mistral**
- **Docker** for packaging

## Running it

Start Ollama and pull the model first:

```bash
ollama pull mistral
ollama serve
```

Then the service:

```bash
./mvnw spring-boot:run        # http://localhost:8080
./mvnw test                   # tests
./mvnw clean package          # build the jar
```

With Docker:

```bash
docker build -t agentic-chatbot-backend .
docker run -p 8080:8080 agentic-chatbot-backend
```

Point the container at your Ollama host if it is not on localhost.

## Author

Sabir Rochdi — Casablanca, Morocco
[linkedin.com/in/sabir-rochdi](https://www.linkedin.com/in/sabir-rochdi/)
