package az.discount.task.services;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {


    public String calculateEarlyBirdDiscount(LocalDate bookingDate, LocalDate eventDate){

        long daysBetween = ChronoUnit.DAYS.between(bookingDate, eventDate);

        if (daysBetween >= 30) {
            return "You received a 15% early bird discount!";
        }

        return "No discount available.";
    }
    

}
