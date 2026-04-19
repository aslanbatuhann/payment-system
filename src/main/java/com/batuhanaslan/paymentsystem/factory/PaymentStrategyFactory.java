package com.batuhanaslan.paymentsystem.factory;

import com.batuhanaslan.paymentsystem.model.PaymentType;
import com.batuhanaslan.paymentsystem.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentStrategyFactory {
    private final Map<String, PaymentStrategy> strategyMap;

    public PaymentStrategyFactory(Map<String, PaymentStrategy> strategyMap) {
        this.strategyMap = strategyMap;
    }

    public PaymentStrategy getPaymentStrategy(PaymentType paymentType) {
        PaymentStrategy strategy = strategyMap.get(paymentType.name());

        return strategy;
    }
}
