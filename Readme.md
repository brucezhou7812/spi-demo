# Java Module SPI Demo

This project demonstrates how to use the Java Platform Module System (JPMS) together with the Service Provider Interface (SPI) mechanism.

## Project Structure

```text
api/
paypal-provider/
wechat-provider/
consumer/
mods/
```

## 1. Compile

Compile the modules in the following order:

### 1.1 Compile API Module

```bash
javac -d mods/com.example.payment.api \
    api/src/main/java/com/example/payment/api/*.java \
    api/src/module-info.java
```

### 1.2 Compile PayPal Provider Module

```bash
javac --module-path mods \
    -d mods/com.example.payment.core.paypal \
    paypal-provider/src/main/java/com/example/payment/core1/*.java \
    paypal-provider/src/module-info.java
```

### 1.3 Compile WeChat Provider Module

```bash
javac --module-path mods \
    -d mods/com.example.payment.core.wechat \
    wechat-provider/src/main/java/com/example/payment/core/*.java \
    wechat-provider/src/module-info.java
```

### 1.4 Compile Consumer Module

```bash
javac --module-path mods \
    -d mods/com.example.consumer \
    consumer/src/main/java/com/example/consumer/*.java \
    consumer/src/module-info.java
```

## 2. Run

```bash
java --module-path mods \
    -m com.example.consumer/com.example.consumer.Main
```

## 3. Expected Output

```text
Processing WeChat payment of $100.0
Processing PayPal payment of $100.0
```

## Technologies Used

- Java Modules (JPMS)
- ServiceLoader
- Service Provider Interface (SPI)
- Java 17+