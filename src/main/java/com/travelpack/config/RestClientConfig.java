package com.travelpack.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.builder()
                .build();
    }

    @Bean
    public RestClient openMeteoRestClient() {
        return RestClient.builder()
                .baseUrl("https://api.open-meteo.com/v1")
                .defaultHeader("Accept", "application/json")
                .build();
    }

    @Bean
    public RestClient geocodingRestClient() {
        return RestClient.builder()
                .baseUrl("https://geocoding-api.open-meteo.com/v1")
                .defaultHeader("Accept", "application/json")
                .build();
    }
}