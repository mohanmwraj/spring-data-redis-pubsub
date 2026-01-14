package com.example.redis_pubsub.consumer;

import org.jspecify.annotations.Nullable;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;

public class PaytmClientApp implements MessageListener {


    @Override
    public void onMessage(Message message, byte @Nullable [] pattern) {
        System.out.println("PaytmClientApp consumed events -> " +message.toString());
    }
}
