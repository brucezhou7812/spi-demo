package com.example.consumer;

import com.example.payment.api.PaymentService;

import java.util.ServiceLoader;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<PaymentService> loader = ServiceLoader.load(PaymentService.class);
        for (PaymentService service : loader) {
            service.pay(100.0);
        }

    }
}