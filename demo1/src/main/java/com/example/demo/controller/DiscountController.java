package com.example.demo.controller;

import com.example.demo.service.EarlyBirdDiscountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class DiscountController {
    private final Optional<EarlyBirdDiscountService> discountService;

    public DiscountController(Optional<EarlyBirdDiscountService> discountService) {
        this.discountService = discountService;
    }
    @GetMapping("/discount")
    public String getDiscount(
            @RequestParam String bookingDate,
            @RequestParam String eventDate) {

        if (discountService.isEmpty()) {
            return "Sorry :/ Unfortunately,we don't have that discount active right now.";
        }

        LocalDate booking = LocalDate.parse(bookingDate);
        LocalDate event = LocalDate.parse(eventDate);

        return discountService.get().calculateDiscount(booking, event);
    }
}

