package com.example.solution.services;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {
    public String calculateDiscount(String eventDate, String bookingDate) {
        LocalDate eventDateTime = LocalDate.parse(eventDate);
        LocalDate bookingDateTime = LocalDate.parse(bookingDate);

        long daysBetween = ChronoUnit.DAYS.between(bookingDateTime, eventDateTime);

        if (daysBetween > 30){
            return "You get discount";
        }else {
            return "No discount";
        }
    }
}
