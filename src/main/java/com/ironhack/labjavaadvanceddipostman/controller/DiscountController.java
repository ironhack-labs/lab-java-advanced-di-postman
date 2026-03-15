package com.ironhack.labjavaadvanceddipostman.controller;

import com.ironhack.labjavaadvanceddipostman.service.EarlyBirdDiscountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class DiscountController {

    private final Optional<EarlyBirdDiscountService> earlyBirdDiscountService;

    public DiscountController(Optional<EarlyBirdDiscountService> earlyBirdDiscountService) {
        this.earlyBirdDiscountService = earlyBirdDiscountService;
    }

    @GetMapping("/discount")
    public ResponseEntity<String> getDiscount(@RequestParam String eventDate, @RequestParam String bookingDate) {
        if (earlyBirdDiscountService.isEmpty()) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("EarlyBirdService feature is currently disabled.");
        }

        try {
            String result = earlyBirdDiscountService.get().calculateDiscount(eventDate, bookingDate);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}