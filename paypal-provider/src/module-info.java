module com.exaple.payment.core.paypal {
    requires com.example.payment.api;
    provides com.example.payment.api.PaymentService with com.example.payment.core1.PaypalPayment;
}