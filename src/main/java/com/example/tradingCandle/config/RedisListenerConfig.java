package com.example.tradingCandle.config;

import com.example.tradingCandle.subscriber.CandleSubscriber;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;

@Configuration
public class RedisListenerConfig {
    @Bean
    public RedisMessageListenerContainer container(
        RedisConnectionFactory connectionFactory , 
        MessageListenerAdapter listenerAdapter ){

    RedisMessageListenerContainer container = new RedisMessageListenerContainer() ; 
    container.setConnectionFactory(connectionFactory);
    container.addMessageListener(listenerAdapter, new ChannelTopic("candle-channel"));
    return container ; 
    }
    @Bean
    public MessageListenerAdapter listenerAdapter(CandleSubscriber subscriber){
        return new MessageListenerAdapter(subscriber, "onMessage");
    }
}
