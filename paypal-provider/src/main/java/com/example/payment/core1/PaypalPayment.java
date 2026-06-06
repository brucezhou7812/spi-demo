package com.example.payment.core1;

import com.example.payment.api.PaymentService;

public class PaypalPayment implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Processing Payral payment of $" + amount);
        // Here you would add the actual logic to integrate with Payral's payment API
    }
}
