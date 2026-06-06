package com.example.payment.core;

import com.example.payment.api.PaymentService;

public class WechatPayment implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Processing WeChat payment of $" + amount);
        // Here you would add the actual logic to integrate with WeChat's payment API
    }
}
