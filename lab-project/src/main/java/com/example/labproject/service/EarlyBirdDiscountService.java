package com.example.labproject.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {
    public String getDiscount(LocalDate bookingDate, LocalDate eventDate){
        if(ChronoUnit.DAYS.between(bookingDate,eventDate)>=30){
            return "You have a 15% discount";
        } return "You don't have a discount";
    }
}
