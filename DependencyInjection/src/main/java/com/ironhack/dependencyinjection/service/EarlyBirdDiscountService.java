package com.ironhack.dependencyinjection.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
//Because of we use Config class We dont write @Service annotation here . Why ?
//because we have Config class and under @Bean annotation we create Service class beans
//with the help of config class
public class EarlyBirdDiscountService {

    private static final int DISCOUNT_DAYS_THRESHOLD = 30;
    private static final double DISCOUNT_PERCENTAGE = 15.0;

    public String calculateDiscount(LocalDate bookingDate, LocalDate eventDate) {

        long daysBetween = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysBetween >= DISCOUNT_DAYS_THRESHOLD) {
            return "Early bird discount applied: " + DISCOUNT_PERCENTAGE + "%";
        } else if (daysBetween > 0) {
            return "No early bird discount. Booking made too late.";
        } else {
            return "Invalid booking date. Booking must be before event date.";
        }
    }
}