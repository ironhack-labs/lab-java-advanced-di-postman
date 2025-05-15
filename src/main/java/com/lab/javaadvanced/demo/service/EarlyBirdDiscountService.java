package com.lab.javaadvanced.demo.service;

import java.time.LocalDate;
import java.time.Period;
import org.springframework.stereotype.Service;

@Service
public class EarlyBirdDiscountService {

    private static final int MINIMUM_DAYS_FOR_DISCOUNT = 30;
    private static final double DISCOUNT_PERCENTAGE = 15.0;

    /**
     * Calculates the discount percentage based on how early the booking is made.
     *
     * @param eventDate The date of the event
     * @param bookingDate The date when the booking is made
     * @return The discount percentage or 0 if no discount applies
     */
    public DiscountResult calculateDiscount(LocalDate eventDate, LocalDate bookingDate) {
        if (eventDate == null || bookingDate == null) {
            return new DiscountResult(0.0, "Missing date information");
        }

        if (bookingDate.isAfter(eventDate)) {
            return new DiscountResult(0.0, "Booking date cannot be after event date");
        }

        int daysDifference = Period.between(bookingDate, eventDate).getDays();

        if (daysDifference >= MINIMUM_DAYS_FOR_DISCOUNT) {
            return new DiscountResult(DISCOUNT_PERCENTAGE,
                    String.format("Early bird discount of %.1f%% applied! Booking made %d days in advance.",
                            DISCOUNT_PERCENTAGE, daysDifference));
        } else {
            return new DiscountResult(0.0,
                    String.format("No discount available. Booking must be made at least %d days in advance.",
                            MINIMUM_DAYS_FOR_DISCOUNT));
        }
    }

    /**
     * Inner class to represent the discount calculation result
     */
    public static class DiscountResult {
        private final double discountPercentage;
        private final String message;

        public DiscountResult(double discountPercentage, String message) {
            this.discountPercentage = discountPercentage;
            this.message = message;
        }

        public double getDiscountPercentage() {
            return discountPercentage;
        }

        public String getMessage() {
            return message;
        }
    }
}