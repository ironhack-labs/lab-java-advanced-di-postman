package com.example.LAB_AdvancedDI_And_Postman.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EarlyBirdDiscountService {
public String calculate(LocalDate booking, LocalDate event){
    long days= ChronoUnit.DAYS.between(booking,event);

    if(days>=30){
        return "You have received 15% discount";
    }
    if(days>=15){
        return "You have received 5% discount";
    }
    return "Too late for any discount";
}
}
