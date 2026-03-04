package com.example.Advanced.DI.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {

    public String calculateDiscount(LocalDate bookingDate, LocalDate eventDate) {

        long daysBetween = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysBetween >= 30) {
            return "You received a 15% early bird discount!";
        }

        return "No discount applied.";
    }
}
