package com.example.redis_pubsub.producer;

import com.example.redis_pubsub.dto.PaymentRequest;
import lombok.AllArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@AllArgsConstructor
public class PaytmProducer {

    private final RedisTemplate<Object, Object> redisTemplate;
    private ChannelTopic channelTopic;

    private StringRedisTemplate stringRedisTemplate;

    public String doTransaction(PaymentRequest paymentRequest) {
        try{
            redisTemplate.convertAndSend(channelTopic.getTopic(),
                    new ObjectMapper().writeValueAsString(paymentRequest));
        } catch(Exception e){
            e.printStackTrace();
        }

        return "Payment Request has been initiated .....";
    }


}
