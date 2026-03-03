package com.ironhack.labdi.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {

    public String calculateDiscount(LocalDate bookingDate, LocalDate eventDate) {

        long daysBetween = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysBetween >= 30) {
            return "You get 15% early bird discount!";
        } else if (daysBetween > 0) {
            return "No discount. Booking too late.";
        } else {
            return "Invalid dates. Booking date must be before event date.";
        }
    }
}