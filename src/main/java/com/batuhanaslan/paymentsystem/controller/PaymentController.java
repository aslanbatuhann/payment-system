package com.batuhanaslan.paymentsystem.controller;

import com.batuhanaslan.paymentsystem.dto.PaymentRequest;
import com.batuhanaslan.paymentsystem.dto.PaymentResponse;
import com.batuhanaslan.paymentsystem.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private PaymentService paymentService;


    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse pay(@RequestBody PaymentRequest request) {
        return paymentService.processPayment(request.getPaymentType(), request.getAmount());
    }
}
