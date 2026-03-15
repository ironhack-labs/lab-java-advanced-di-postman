package com.ironhack.labjavaadvanceddipostman.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {

    public String calculateDiscount(String eventDate, String bookingDate) {
        try {
            LocalDate eventLocalDate = LocalDate.parse(eventDate);
            LocalDate bookingLocalDate = LocalDate.parse(bookingDate);

            if (bookingLocalDate.isAfter(eventLocalDate)) {
                throw new IllegalArgumentException("Booking date cannot be after the event date.");
            }

            long bookingDays = ChronoUnit.DAYS.between(bookingLocalDate, eventLocalDate);

            if (bookingDays >= 30) {
                return "15% discount";
            }
            return "No discount";

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please use YYYY-MM-DD format.");
        }
    }
}