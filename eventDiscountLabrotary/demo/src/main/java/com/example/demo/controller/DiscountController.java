package com.example.demo.controller;

import com.example.demo.service.EarlyBirdDiscountService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

/**
 * REST controller that exposes the early bird discount calculation endpoint.
 * Uses constructor injection and gracefully handles cases when the feature is disabled.
 */
@RestController
@RequestMapping("/api/discount")
public class DiscountController {

    private final EarlyBirdDiscountService discountService;

    /**
     * Constructor-based dependency injection.
     * The service is optional (may be null when feature is disabled).
     */
    public DiscountController(EarlyBirdDiscountService discountService) {
        this.discountService = discountService;
    }

    /**
     * Calculates early bird discount based on provided dates.
     *
     * @param eventDate   date of the event (ISO format: YYYY-MM-DD)
     * @param bookingDate date of booking (ISO format: YYYY-MM-DD)
     * @return discount message or service unavailable response
     */
    @GetMapping
    public ResponseEntity<String> getDiscount(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate eventDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bookingDate) {

        if (discountService == null) {
            return ResponseEntity.status(503)
                    .body("Early bird discount feature is currently disabled.");
        }

        String result = discountService.calculateDiscount(eventDate, bookingDate);
        return ResponseEntity.ok(result);
    }
}