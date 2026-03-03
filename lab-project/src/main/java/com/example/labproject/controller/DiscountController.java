package com.example.labproject.controller;

import com.example.labproject.service.EarlyBirdDiscountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
@RequestMapping("/api/discount")
@RestController
public class DiscountController {
    private final EarlyBirdDiscountService earlyBirdDiscountService;
    public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService){
        this.earlyBirdDiscountService=earlyBirdDiscountService;
    }
    @GetMapping
    public String getDiscount(@RequestParam LocalDate bookingDate,@RequestParam LocalDate eventDate){
        if (earlyBirdDiscountService == null) return "The discount feature is currently not enabled in the system configuration.";
        return earlyBirdDiscountService.getDiscount(bookingDate,eventDate);
    }
}
