package com.beetloop.im.marketresearch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Market Research microservice - main entry point.
 * Default port: 8082
 */
@SpringBootApplication
public class MarketResearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(MarketResearchApplication.class, args);
    }
}
