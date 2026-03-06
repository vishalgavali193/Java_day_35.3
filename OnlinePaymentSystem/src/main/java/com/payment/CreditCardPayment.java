package com.payment;

import jakarta.persistence.*;

@Entity
public class CreditCardPayment extends Payment {

    private String cardNumber;
    private String cardType;

    public CreditCardPayment() {}

    public CreditCardPayment(double amount,String date,String cardNumber,String cardType) {
        super(amount,date);
        this.cardNumber = cardNumber;
        this.cardType = cardType;
    }
}