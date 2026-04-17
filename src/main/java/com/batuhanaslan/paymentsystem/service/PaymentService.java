package com.batuhanaslan.paymentsystem.service;

import com.batuhanaslan.paymentsystem.dto.PaymentResponse;
import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Ödeme işlemini yönetir.
 */

@Service
public class PaymentService {

    private final Map<String, PaymentStrategy> paymentStrategies;

    public PaymentService(Map<String, PaymentStrategy> paymentStrategies) {
        this.paymentStrategies = paymentStrategies;
    }

    public PaymentResponse processPayment(String paymentType, double amount) {
        PaymentStrategy paymentStrategy = paymentStrategies.get(paymentType);

        paymentStrategy.pay(amount);

        return new PaymentResponse(
                "Ödeme başarıyla tamamlandı",
                paymentType,
                amount
        );
    }
}
