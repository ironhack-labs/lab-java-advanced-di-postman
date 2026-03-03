package com.example.demo.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Service responsible for calculating early bird discounts based on the time difference
 * between the booking date and the event date.
 */
public class EarlyBirdDiscountService {

    private static final int MIN_DAYS_FOR_DISCOUNT = 30;
    private static final double DISCOUNT_PERCENTAGE = 15.0;

    /**
     * Calculates the applicable discount based on booking timing.
     *
     * @param eventDate   the date when the event takes place
     * @param bookingDate the date when the booking was made
     * @return a message describing the discount result
     */
    public String calculateDiscount(LocalDate eventDate, LocalDate bookingDate) {
        if (eventDate == null || bookingDate == null) {
            return "Invalid input: dates cannot be null.";
        }

        long daysInAdvance = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysInAdvance < 0) {
            return "Invalid booking date: booking cannot be made after the event date.";
        }

        if (daysInAdvance >= MIN_DAYS_FOR_DISCOUNT) {
            return String.format("Congratulations! You qualify for a %.0f%% early bird discount!",
                    DISCOUNT_PERCENTAGE);
        }

        return String.format("No discount applied. Book at least %d days in advance to qualify for early bird discount.",
                MIN_DAYS_FOR_DISCOUNT);
    }
}