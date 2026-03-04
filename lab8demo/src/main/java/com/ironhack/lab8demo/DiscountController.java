package com.ironhack.lab8demo;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Optional;

@RestController
public class DiscountController {
    private final Optional<EarlyBirdDiscountService> discountService;

    public DiscountController(Optional<EarlyBirdDiscountService> discountService) {
        this.discountService = discountService;
    }

    @GetMapping("/api/discount")
    public ResponseEntity<String> getDiscount(
            @RequestParam LocalDate bookingDate,
            @RequestParam LocalDate eventDate) {
        if (discountService.isPresent()) {
            String result = discountService.get().calculateDiscount(bookingDate, eventDate);
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("THE EARLY DISCOUNT IS DISABLED.");
        }

    }
}
