package com.batuhanaslan.paymentsystem.strategy.impl;

import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

/**
 * Mevcut ödeme yöntemi: Kredi Kartı
 */
@Component("creditCard")
public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Kredi kartı ile ödeme yapıldı. Tutar: " + amount);
    }
}
