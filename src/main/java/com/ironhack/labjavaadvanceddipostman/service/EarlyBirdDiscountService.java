package com.ironhack.labjavaadvanceddipostman.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {

    public String calculateDiscount(String eventDate, String bookingDate) {
        LocalDate eventLocalDate = LocalDate.parse(eventDate);
        LocalDate bookingLocalDate = LocalDate.parse(bookingDate);
        long bookingDays = ChronoUnit.DAYS.between(bookingLocalDate, eventLocalDate);

        if (bookingDays >= 30) {
            return "15% discount";
        }
        return "no discount";
    }
}
