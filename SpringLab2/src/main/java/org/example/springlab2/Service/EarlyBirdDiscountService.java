package org.example.springlab2.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {
    public String calculateDiscount(String eventDate, String bookingDate){
        LocalDate eventDatee=LocalDate.parse(eventDate);
        LocalDate bookingDatee=LocalDate.parse(bookingDate);


        long daysBetween = ChronoUnit.DAYS.between(bookingDatee, eventDatee);
        if(daysBetween>30){
            return "You will get 15% discount";
        }
        else if(daysBetween>15){
            return "You will get 5% discount";
        }
        else return "You wont get discount";
    }
}
