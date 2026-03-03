package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class EarlyBirdDiscountService {
    public double discount(LocalDate dateBooked, LocalDate dateEvent, double amount){
        long daysBetwwen = dateBooked.until(dateEvent).getDays()+dateBooked.until(dateEvent).getMonths()* 30L + dateBooked.until(dateEvent).getYears() * 365L;
        BigDecimal amountBig = new BigDecimal(amount);
        if (daysBetwwen<=30){
            amountBig= amountBig.subtract(new BigDecimal(amount*0.15));
            amount = amountBig.doubleValue();
            return amount;
        }
        return -1;
    }
}
