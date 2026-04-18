package com.batuhanaslan.paymentsystem.service;

import com.batuhanaslan.paymentsystem.dto.PaymentResponse;
import com.batuhanaslan.paymentsystem.factory.PaymentStrategyFactory;
import com.batuhanaslan.paymentsystem.model.PaymentType;
import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Service;

/**
 * Ödeme işlemini yönetir.
 */

@Service
public class PaymentService {

    private final PaymentStrategyFactory paymentStrategyFactory;

    public PaymentService(PaymentStrategyFactory paymentStrategyFactory) {
        this.paymentStrategyFactory = paymentStrategyFactory;
    }

    public PaymentResponse processPayment(PaymentType paymentType, double amount) {
        PaymentStrategy paymentStrategy = paymentStrategyFactory.getPaymentStrategy(paymentType);
        String resultMessage = paymentStrategy.pay(amount);

        return new PaymentResponse(resultMessage);
    }
}
