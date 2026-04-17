package com.batuhanaslan.paymentsystem.strategy.impl;

import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

/**
 * Yeni eklenen ödeme yöntemi: PayPal
 */
@Component("paypal")
public class PaypalPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("PayPal ile ödeme yapıldı. Tutar: " + amount);
    }
}
