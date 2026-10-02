package com.fsb.projet1.controllers;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fsb.projet1.services.ChatBootService;

@RestController 
@RequestMapping("/chatbot")
public class ChatBootController {
    private final ChatBootService chatBootService;

    public ChatBootController(ChatBootService chatBootService) {
        this.chatBootService = chatBootService;
    }

    @PostMapping("/message")
    public ResponseEntity<Map<String, String>> sendMessage(
            @RequestBody Map<String, String> request) {

        String message = request.get("message");

        String response =
                chatBootService.getReponses(message);

        return ResponseEntity.ok(
                Map.of(
                    "message", message,
                    "response", response
                )
        );
    }
}
