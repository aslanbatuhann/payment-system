package com.batuhanaslan.paymentsystem.strategy.impl;

import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

/**
 * Yeni eklenen ödeme yöntemi: PayPal
 */
@Component("PAYPAL")
public class PaypalPaymentStrategy implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "PayPal ile ödeme yapıldı. Tutar: " + amount;
    }
}
