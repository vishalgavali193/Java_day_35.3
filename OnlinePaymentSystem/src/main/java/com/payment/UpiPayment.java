package com.payment;

import jakarta.persistence.*;

@Entity
public class UpiPayment extends Payment {

    private String upiId;

    public UpiPayment() {}

    public UpiPayment(double amount,String date,String upiId) {
        super(amount,date);
        this.upiId = upiId;
    }
}