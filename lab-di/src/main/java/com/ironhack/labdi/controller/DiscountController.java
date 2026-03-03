package com.ironhack.labdi.controller;
import com.ironhack.labdi.service.EarlyBirdDiscountService;
import org.springframework.web.bind.annotation.*;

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
    public String getDiscount(@RequestParam LocalDate bookingDate, @RequestParam LocalDate eventDate) {

        if (discountService.isEmpty()) {
            return "Early Bird feature is disabled.";
        }

        return discountService.get().calculateDiscount(bookingDate, eventDate);
    }
}