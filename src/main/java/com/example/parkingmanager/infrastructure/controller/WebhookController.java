package com.example.parkingmanager.infrastructure.controller;

import com.example.parkingmanager.application.dto.WebhookEventDto;
import com.example.parkingmanager.infrastructure.service.parking.ParkingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private final ParkingService parkingService;

    public WebhookController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping
    public ResponseEntity<Void> handleWebhook(@RequestBody WebhookEventDto event) {
        parkingService.process(event);
        return ResponseEntity.ok().build();
    }
}