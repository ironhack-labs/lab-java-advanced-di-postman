package com.example.Advanced.DI.controller;

import com.example.demo.service.EarlyBirdDiscountService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class DiscountController {

    private final EarlyBirdDiscountService discountService;

    public DiscountController(ObjectProvider<EarlyBirdDiscountService> provider) {
        this.discountService = provider.getIfAvailable();
    }

    @GetMapping("/discount")
    public String getDiscount(@RequestParam String bookingDate,
                              @RequestParam String eventDate) {

        if (discountService == null) {
            return "Early bird feature is disabled.";
        }

        return discountService.calculateDiscount(
                LocalDate.parse(bookingDate),
                LocalDate.parse(eventDate)
        );
    }
}
