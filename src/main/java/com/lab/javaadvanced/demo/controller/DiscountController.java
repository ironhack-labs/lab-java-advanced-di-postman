package com.lab.javaadvanced.demo.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lab.javaadvanced.demo.service.EarlyBirdDiscountService;
import com.lab.javaadvanced.demo.service.EarlyBirdDiscountService.DiscountResult;

@RestController
@RequestMapping("/api")
public class DiscountController {

    private final EarlyBirdDiscountService discountService;
    private final boolean serviceEnabled;

    /**
     * Constructor with conditional dependency injection.
     * If the EarlyBirdDiscountService bean is not available (due to the conditional property),
     * the service will be null and serviceEnabled will be false.
     */
    @Autowired(required = false)
    public DiscountController(EarlyBirdDiscountService discountService) {
        this.discountService = discountService;
        this.serviceEnabled = (discountService != null);
    }

    @GetMapping("/discount")
    public ResponseEntity<?> getDiscount(
            @RequestParam(name = "eventDate") String eventDateStr,
            @RequestParam(name = "bookingDate") String bookingDateStr) {

        // Check if the service is enabled
        if (!serviceEnabled) {
            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Early bird discount feature is currently disabled");
        }

        try {
            // Parse date strings to LocalDate objects
            DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE; // Expects format: yyyy-MM-dd
            LocalDate eventDate = LocalDate.parse(eventDateStr, formatter);
            LocalDate bookingDate = LocalDate.parse(bookingDateStr, formatter);

            // Calculate discount
            DiscountResult result = discountService.calculateDiscount(eventDate, bookingDate);

            return ResponseEntity.ok(result);
        } catch (DateTimeParseException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Invalid date format. Please use ISO format (yyyy-MM-dd)");
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An error occurred: " + e.getMessage());
        }
    }
}
