package az.discount.task.controllers;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import az.discount.task.services.EarlyBirdDiscountService;

@RequestMapping("/earlyBird-Discount")
@RestController
public class EarlyBirdDiscountController {

    private final EarlyBirdDiscountService earlyBirdDiscountService;

    public EarlyBirdDiscountController(EarlyBirdDiscountService earlyBirdDiscountService){
        this.earlyBirdDiscountService=earlyBirdDiscountService;
    }

    @GetMapping("/calculate")
    public String getDiscount(
                        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bookingDate,
                        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate eventDate){
        if (earlyBirdDiscountService == null) 
            return "The earlyBirdDiscountis currently not enabled.";
        return earlyBirdDiscountService.calculateEarlyBirdDiscount(bookingDate,eventDate);
    }
}