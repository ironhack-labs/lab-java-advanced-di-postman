package com.example.EarlyBird.Services;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


public class EarlyBirdDiscountService {
    private final int DISCOUNT_PERCENTAGE = 15;
    private final int DAYS_FOR_DISCOUNT = 30;

    public String calculateDays(LocalDate orderDate, LocalDate bookReleaseDate) {
        long daysBetween = ChronoUnit.DAYS.between(bookReleaseDate, orderDate);

        if (daysBetween >= DAYS_FOR_DISCOUNT) {
            return DISCOUNT_PERCENTAGE + "% " + "discount was applied!";
        } else {
            return "Not eligible for discount.";
        }
    }

}
