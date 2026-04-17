package com.batuhanaslan.paymentsystem.dto;

public class PaymentResponse {
    private String message;
    private String paymentType;
    private double amount;

    public PaymentResponse(String message, String paymentType, double amount) {
        this.message = message;
        this.paymentType = paymentType;
        this.amount = amount;
    }

    public String getMessage() {
        return message;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public double getAmount() {
        return amount;
    }
}
