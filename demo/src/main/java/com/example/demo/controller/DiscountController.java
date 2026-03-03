package com.example.demo.controller;

import com.example.demo.service.EarlyBirdDiscountService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/earlybird/api")
public class DiscountController {
    private final EarlyBirdDiscountService earlyBirdDiscountService;

    @Value("${feature.earlybird.enabled}")
    private boolean isEnabled;

    public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService) {
        this.earlyBirdDiscountService = earlyBirdDiscountService;
    }

    @GetMapping("/discount")
    public String getDiscount(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate eventDate,
                              @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bookingDate,
                              @RequestParam double amount){
        double result = earlyBirdDiscountService.discount(bookingDate, eventDate, amount);
        if(!isEnabled){
            return "Service does not work!";
        }
        if (result == -1){
            return "You did not get discount! You will pay $" + amount;
        }
        return "I got discount 15%! You will pay $" + result;
    }
}
