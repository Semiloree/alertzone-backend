package com.example.alertzone_backend.controller;


import com.example.alertzone_backend.dto.IncidentMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final SimpMessagingTemplate messaging;

    // Admin can push a broadcast alert to ALL connected users
    @MessageMapping("/broadcast-alert")   // clients send to /app/broadcast-alert
    public void broadcastAlert(@Payload IncidentMessage message) {
        messaging.convertAndSend("/topic/alerts", message);
    }
}