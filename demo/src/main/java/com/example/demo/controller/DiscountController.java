package com.example.demo.controller;

import com.example.demo.service.EarlyBirdDiscountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class DiscountController {
     private final EarlyBirdDiscountService earlyBirdDiscountService;

    public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService) {
        this.earlyBirdDiscountService = earlyBirdDiscountService;
    }

    @GetMapping("/api/discount")
    public String getDiscount(@RequestParam LocalDate bookingDate,@RequestParam LocalDate eventDate){
        if(bookingDate == null || eventDate == null) return "Invali dates";

        return earlyBirdDiscountService.calculateDiscountPercentage(bookingDate,eventDate);
    }
}
