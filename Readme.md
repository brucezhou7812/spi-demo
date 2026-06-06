1. How to compile:
javac -d mods/com.example.payment.api api/src/main/java/com/example/payment/api/*.java api/src/module-info.java
javac --module-path mods -d mods/com.exaple.payment.core.paypal paypal-provider/src/main/java/com/example/payment/core1/*.java paypal-provider/src/module-info.java
javac --module-path mods -d mods/com.exaple.payment.core.wechat wechat-provider/src/main/java/com/example/payment/core/*.java wechat-provider/src/module-info.java
javac --module-path mods -d mods/com.exaple.consumer consumer/src/main/java/com/example/consumer/*.java consumer/src/module-info.java

2. How to run:
java --module-path mods -m com.example.consumer/com.example.consumer.Main

3. Expected output:
   Processing WeChat payment of $100.0
   Processing Payral payment of $100.0
