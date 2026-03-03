package org.example.springlab2.Controller;

import org.example.springlab2.Service.EarlyBirdDiscountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DiscountController {
    private final EarlyBirdDiscountService earlyBirdDiscountService;
    public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService){
        this.earlyBirdDiscountService=earlyBirdDiscountService;
    }

    @GetMapping("/discount")
    public String getDiscount(@RequestParam String eventDate, @RequestParam String bookingDate){
        if(earlyBirdDiscountService==null){
            return "Discount feature is disabled";
        }
        return earlyBirdDiscountService.calculateDiscount(eventDate, bookingDate);
    }

}
