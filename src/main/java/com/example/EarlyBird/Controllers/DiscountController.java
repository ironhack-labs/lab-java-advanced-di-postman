package com.example.EarlyBird.Controllers;

import com.example.EarlyBird.Services.EarlyBirdDiscountService;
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

    @GetMapping("/discount")
    public String returnCalculatedDiscount(@RequestParam LocalDate bookReleaseDate, @RequestParam LocalDate orderDate) {
        if (discountService.isEmpty()) {
            return "Discount service is currently disabled";
        }

        return discountService.get().calculateDays(bookReleaseDate, orderDate);
    }
}
