package com.ironhack.dependencyinjection.controller;

import com.ironhack.dependencyinjection.service.EarlyBirdDiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
public class DiscountController {

    @Autowired(required = false)
    private EarlyBirdDiscountService discountService;

    @GetMapping("/discount")
    public String getDiscount(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate eventDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bookingDate
    ) {

        if (discountService == null) {
            return "Early bird discount feature is disabled.";
        }

        return discountService.calculateDiscount(bookingDate, eventDate);
    }
}