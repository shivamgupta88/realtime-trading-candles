package com.example.tradingCandle.subscriber;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.example.tradingCandle.model.Candle;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CandleSubscriber implements MessageListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String messageBody = new String(message.getBody());
            Candle candle = objectMapper.readValue(messageBody, Candle.class);

            messagingTemplate.convertAndSend("/topic/candles", candle);
            System.out.println(" Broadcasted to WebSocket: " + candle);

        } catch (Exception e) {
            System.err.println("❌ Error processing message: " + e.getMessage());
            e.printStackTrace();

        }
    }

    private static final Logger logger = LoggerFactory.getLogger(CandleSubscriber.class);

    public void onMessage(String message) {
        logger.info("Received message from Redis channel: {}", message);
        // Process candle data here
        // You can parse the message and handle it accordingly
    }
}