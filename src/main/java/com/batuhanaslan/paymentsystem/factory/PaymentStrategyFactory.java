package com.batuhanaslan.paymentsystem.factory;

import com.batuhanaslan.paymentsystem.model.PaymentType;
import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import com.batuhanaslan.paymentsystem.strategy.impl.CreditCardPaymentStrategy;
import com.batuhanaslan.paymentsystem.strategy.impl.PaypalPaymentStrategy;
import org.springframework.stereotype.Component;

@Component
public class PaymentStrategyFactory {
    private final CreditCardPaymentStrategy creditCardPaymentStrategy;
    private final PaypalPaymentStrategy paypalPaymentStrategy;

    public PaymentStrategyFactory(CreditCardPaymentStrategy creditCardPaymentStrategy, PaypalPaymentStrategy paypalPaymentStrategy) {
        this.creditCardPaymentStrategy = creditCardPaymentStrategy;
        this.paypalPaymentStrategy = paypalPaymentStrategy;
    }

    public PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
        return switch (paymentType) {
            case PAYPAL -> paypalPaymentStrategy;
            case CREDIT_CARD -> creditCardPaymentStrategy;
        };
    }
}
