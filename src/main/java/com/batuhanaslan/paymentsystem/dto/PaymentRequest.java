package com.batuhanaslan.paymentsystem.dto;

import com.batuhanaslan.paymentsystem.model.PaymentType;

public class PaymentRequest {
    private PaymentType paymentType;
    private double amount;

    public PaymentRequest() {
    }

    public PaymentRequest(PaymentType paymentType, double amount) {
        this.paymentType = paymentType;
        this.amount = amount;
    }

    public PaymentType getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(PaymentType paymentType) {
        this.paymentType = paymentType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
