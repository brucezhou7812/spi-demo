module com.example.consumer {
    requires com.example.payment.api;
    uses com.example.payment.api.PaymentService;
}