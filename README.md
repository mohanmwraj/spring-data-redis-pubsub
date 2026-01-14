# Redis Pub/Sub - Spring Boot Application

A Spring Boot application demonstrating Redis Publish/Subscribe messaging pattern for payment transaction processing.

---

## How to Execute the Project

### Prerequisites
- Java 21+
- Maven 3.x
- Redis Server running on `localhost:6379`

### Steps to Run

1. **Start Redis Server**
   ```bash
   redis-server
   ```

2. **Build and Run the Application**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **The application will start on port `9191`**

### Sample Data

To test the Pub/Sub functionality, you can publish a payment request. Create a REST controller or use the `PaytmProducer` service with the following sample data:

```json
{
  "transactionId": "TXN123456789",
  "srcAc": "ACC001",
  "destAc": "ACC002",
  "amount": 1500.00,
  "txDate": "2026-01-14T10:30:00.000+00:00"
}
```

---

## Redis as Pub/Sub Architecture

```
┌─────────────────┐         ┌─────────────────┐         ┌─────────────────┐
│  PaytmProducer  │ ──────▶ │  Redis Channel  │ ──────▶ │ PaytmClientApp  │
│   (Publisher)   │ PUBLISH │ (paytm-channel) │ MESSAGE │  (Subscriber)   │
└─────────────────┘         └─────────────────┘         └─────────────────┘
```

### Important Classes

| Class | Description |
|-------|-------------|
| `RedisMQConfig` | Configuration class that sets up Redis connection, channel topic, message listener adapter, and listener container. |
| `PaytmProducer` | Service class that publishes payment request messages to the Redis channel. |
| `PaytmClientApp` | Message listener that consumes and processes messages from the Redis channel. |
| `PaymentRequest` | DTO class representing a payment transaction with transaction details. |

---

## Redis CLI Commands

### Start Redis Server
```bash
redis-server
```

### Connect to Redis CLI
```bash
redis-cli
```

### Subscribe to a Channel
```bash
SUBSCRIBE paytm-channel
```

### Publish a Message to Channel
```bash
PUBLISH paytm-channel '{"transactionId":"TXN001","srcAc":"ACC001","destAc":"ACC002","amount":100.0}'
```

### List All Channels with Active Subscribers
```bash
PUBSUB CHANNELS
```

### Count Subscribers on a Channel
```bash
PUBSUB NUMSUB paytm-channel
```

### Pattern-based Subscribe
```bash
PSUBSCRIBE paytm-*
```

### Unsubscribe from a Channel
```bash
UNSUBSCRIBE paytm-channel
```

---

## Redis Functions Used in Project

| Function/Class | Description |
|----------------|-------------|
| `RedisTemplate.convertAndSend()` | Publishes a message to the specified Redis channel topic. |
| `StringRedisTemplate` | Redis template specifically for String-based key-value operations. |
| `ChannelTopic` | Represents a Redis channel topic for Pub/Sub messaging. |
| `RedisMessageListenerContainer` | Container that manages message listener subscriptions and message dispatch. |
| `MessageListenerAdapter` | Adapter that delegates message handling to a target listener object. |
| `MessageListener.onMessage()` | Callback method invoked when a message is received on the subscribed channel. |
| `RedisConnectionFactory` | Factory for creating Redis connections used by templates and listeners. |

---

## Project Structure

```
src/main/java/com/example/redis_pubsub/
├── RedisPubsubApplication.java    # Main Spring Boot application
├── config/
│   └── RedisMQConfig.java         # Redis Pub/Sub configuration
├── consumer/
│   └── PaytmClientApp.java        # Message consumer/subscriber
├── dto/
│   └── PaymentRequest.java        # Payment request DTO
└── producer/
    └── PaytmProducer.java         # Message producer/publisher
```

---

## Configuration

**application.properties**
```properties
spring.application.name=redis-pubsub
server.port=9191
```

> **Note:** By default, Spring Boot connects to Redis at `localhost:6379`. To customize, add:
> ```properties
> spring.data.redis.host=localhost
> spring.data.redis.port=6379
> ```
