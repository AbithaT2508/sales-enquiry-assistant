
package com.salesassistant.enquiry.ai.ollama;

import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

@Component
public class OllamaClient {

    private final JsonMapper objectMapper;
    private final HttpClient httpClient;

    public OllamaClient(JsonMapper objectMapper) {
        this.objectMapper = objectMapper;

        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public String generate(String prompt) {

        try {
            Map<String, Object> requestBody = Map.of(
                    "model", "llama3.2:1b",
                    "prompt", prompt,
                    "stream", false,
                    "format", "json",
                    "keep_alive", "30m",
                    "options", Map.of(
                            "temperature", 0,
                            "num_predict", 250
                    )
            );

            String jsonBody =
                    objectMapper.writeValueAsString(requestBody);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(
                            "http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(300))
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                throw new IllegalStateException(
                        "Ollama API error: " + response.body());
            }

            Map responseJson = objectMapper.readValue(
                    response.body(), Map.class
            );

            Object generatedResponse = responseJson.get("response");

            if (generatedResponse == null) {
                throw new IllegalStateException(
                        "Ollama returned an empty response");
            }

            return generatedResponse.toString();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Ollama request was interrupted", e);

        }  catch (IOException e) {
        e.printStackTrace();
        throw new IllegalStateException("Failed to communicate with Ollama: " + e.getMessage(), e);
    }
    }
}
