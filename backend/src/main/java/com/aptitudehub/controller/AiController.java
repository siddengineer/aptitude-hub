package com.aptitudehub.controller;

import com.aptitudehub.dto.ChatDTOs.*;
import com.aptitudehub.service.AiService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    @Autowired
    private AiService aiService;

    /**
     * POST /api/ai/chat
     * Frontend sends { message, problemContext } — key never leaves the server.
     */
    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest req) {
        ChatResponse response = aiService.chat(req.getMessage(), req.getProblemContext());
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/ai/status — lets frontend check if AI is configured
     */
    @GetMapping("/status")
    public ResponseEntity<?> status() {
        return ResponseEntity.ok(java.util.Map.of("configured", aiService.isConfigured()));
    }
}
