package com.example.LAB_AdvancedDI_And_Postman.controller;

import com.example.LAB_AdvancedDI_And_Postman.service.EarlyBirdDiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
    public class DiscountController{
        @Autowired(required = false)
        private EarlyBirdDiscountService discountService;

        @GetMapping("/discount")
        public String getDiscount(@RequestParam String bookingDate, @RequestParam String eventDate){
            if (discountService == null) {
                return "This service is closed for now.";
            }
            LocalDate booking=LocalDate.parse(bookingDate);
            LocalDate event=LocalDate.parse(eventDate);
            return discountService.calculate(booking,event);
        }
    }

