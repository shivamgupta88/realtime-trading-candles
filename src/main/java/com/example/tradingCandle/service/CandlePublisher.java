package com.example.tradingCandle.service;

import java.util.Random;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.tradingCandle.model.Candle;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CandlePublisher {
    
    private final RedisTemplate<String , Object> redisTemplate ; 
    private final Random random = new Random();

    private double lastClose = 100; 

    @Scheduled(fixedRate =  2000)
    public void publishFakeCandle(){
        double open = lastClose ; 
        double volatility = 2.0 ; 

        double close = open + (random.nextDouble()*volatility*2) - volatility ; 
        double high = Math.max(open, close) + random.nextDouble()*volatility ; 
        double low = Math.min(open, close) - random.nextDouble()*volatility ; 

        if(low < 1) low = 1.0 ; 
        lastClose = close ; 
        
        Candle candle = new Candle(
            Math.round(open * 100.0) / 100.0,
            Math.round(close * 100.0) / 100.0,
            Math.round(high * 100.0) / 100.0,
            Math.round(low * 100.0) / 100.0,
            System.currentTimeMillis() 
        );
        // Publish to Redis channel
        redisTemplate.convertAndSend("candle-channel", candle);
        
        System.out.println("📊 Published Candle: " + candle);
    }
}
