package com.batuhanaslan.paymentsystem.strategy.impl;

import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

/**
 * Mevcut ödeme yöntemi: Kredi Kartı
 */
@Component("CREDIT_CARD")
public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public String pay(double amount) {
        return "Kredi kartı ile ödeme yapıldı. Tutar: " + amount;
    }
}
