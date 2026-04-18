package com.batuhanaslan.paymentsystem.dto;

public class PaymentResponse {
    private String message;

    public PaymentResponse() {
    }
    public PaymentResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
