package com.example.solution.controller;

import com.example.solution.services.EarlyBirdDiscountService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DiscountController {
    private final EarlyBirdDiscountService earlyBirdDiscountService;

    public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService) {
        this.earlyBirdDiscountService = earlyBirdDiscountService;
    }

    @GetMapping("/api/discount")
    public String getDiscount(@RequestParam String eventDate, @RequestParam String bookingDate) {

        if (earlyBirdDiscountService == null) {
            return "Early bird feature is disabled";
        }

        return earlyBirdDiscountService.calculateDiscount(eventDate, bookingDate);
    }
}
