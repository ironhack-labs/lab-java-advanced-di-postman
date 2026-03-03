package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class EarlyBirdDiscountService {
    public String calculateDiscountPercentage(LocalDate bookingDate ,LocalDate eventDate ){
        if(ChronoUnit.DAYS.between(bookingDate,eventDate)>=30){
            return "Discount 15% applied";
        } return "Discount did not apply";
    }
}
