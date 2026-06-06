module com.example.payment.core.wechat {
    requires com.example.payment.api;
    provides com.example.payment.api.PaymentService with com.example.payment.core.WechatPayment;
}