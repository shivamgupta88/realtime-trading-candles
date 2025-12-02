package com.example.tradingCandle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TradingCandleApplication {

	public static void main(String[] args) {
		SpringApplication.run(TradingCandleApplication.class, args);
	}

}
