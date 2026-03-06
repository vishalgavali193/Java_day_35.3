package com.payment;

import jakarta.persistence.*;

@Entity
public class NetBankingPayment extends Payment {

    private String bankName;

    public NetBankingPayment() {}

    public NetBankingPayment(double amount,String date,String bankName) {
        super(amount,date);
        this.bankName = bankName;
    }
}