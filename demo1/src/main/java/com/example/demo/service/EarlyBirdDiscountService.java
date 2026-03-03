package com.example.demo.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class EarlyBirdDiscountService {
    public String calculateDiscount(LocalDate bookingDate, LocalDate eventDate) {
        long daysBetween = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysBetween >= 30) {
            return "15% discount applied succesfully,enjoy your purchase!";
        } else if (daysBetween > 0) {
            return "No discount.";
        }
        return "Invalid date";
    }
}
