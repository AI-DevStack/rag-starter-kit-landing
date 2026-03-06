package com.mitesh.rag.core.ports;

import com.mitesh.rag.core.model.RAGResponse;

import java.util.Map;
import java.util.stream.Stream;

/**
 * Port interface for chat/LLM providers.
 * Implementations (adapters) provide concrete chat completions
 * using services like OpenAI, LangChain4j/Ollama, etc.
 * This is a primary port in the hexagonal architecture.
 */
public interface ChatProvider {

    /**
     * Send a single prompt and get a response.
     *
     * @param prompt the user prompt
     * @return the model's response text
     */
    String chat(String prompt);

    /**
     * Send a system message and user message to the model.
     *
     * @param systemMessage the system/context message
     * @param userMessage   the user's message
     * @return the model's response text
     */
    String chat(String systemMessage, String userMessage);

    /**
     * Chat using a template with variable substitution.
     *
     * @param promptTemplate the template string with {variable} placeholders
     * @param variables      map of variable names to values
     * @return the model's response text
     */
    String chatWithTemplate(String promptTemplate, Map<String, Object> variables);

    /**
     * Chat and return a detailed RAGResponse including token usage and metadata.
     *
     * @param prompt the user prompt
     * @return detailed RAGResponse with answer and metadata
     */
    RAGResponse chatDetailed(String prompt);

    /**
     * Stream the chat response token by token.
     *
     * @param prompt the user prompt
     * @return stream of response tokens
     */
    Stream<String> streamChat(String prompt);

    /**
     * Get the name of this chat provider.
     *
     * @return provider name (e.g., "openai", "langchain4j")
     */
    String getProviderName();

    /**
     * Get the model name used for chat completions.
     *
     * @return model name (e.g., "gpt-4o-mini", "llama3")
     */
    String getModel();
}
