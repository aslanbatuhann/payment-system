package com.batuhanaslan.paymentsystem.strategy;

/**
 * Tüm ödeme yöntemleri bu interface'i implement eder.
 * Böylece yeni ödeme yöntemleri eklenirken mevcut kod değiştirilmez.
 */
public interface PaymentStrategy {

    String pay(double amount);

}
