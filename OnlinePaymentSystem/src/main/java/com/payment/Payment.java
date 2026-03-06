package com.payment;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double amount;

    private String date;

    public Payment() {}

    public Payment(double amount, String date) {
        this.amount = amount;
        this.date = date;
    }

    public int getId() { return id; }

    public double getAmount() { return amount; }

    public String getDate() { return date; }

    public void setAmount(double amount) { this.amount = amount; }

    public void setDate(String date) { this.date = date; }
}