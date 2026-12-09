
package com.salesassistant.enquiry.controller;

import com.salesassistant.enquiry.ai.ollama.OllamaClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/test")
public class OllamaTestController {

    private final OllamaClient ollamaClient;

    public OllamaTestController(OllamaClient ollamaClient) {
        this.ollamaClient = ollamaClient;
    }

    @GetMapping("/ollama")
    public Map<String, String> testOllama() {

        String response = ollamaClient.generate(
                "Reply with exactly: Ollama connected successfully"
        );

        return Map.of("response", response);
    }
}
