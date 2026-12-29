package com.example.parkingmanager.infrastructure.controller;

import com.example.parkingmanager.application.dto.RevenueFilter;
import com.example.parkingmanager.application.dto.RevenueResponse;
import com.example.parkingmanager.infrastructure.service.parking.logic.RevenueFacade;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/revenue")
public class RevenueController {

    private final RevenueFacade revenueFacade;

    public RevenueController(RevenueFacade revenueFacade) {
        this.revenueFacade = revenueFacade;
    }

    @GetMapping
    public ResponseEntity<RevenueResponse> getRevenue() {
        return ResponseEntity.ok(revenueFacade.executeDefault());
    }
}