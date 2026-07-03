package com.travelpack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableCaching
@ComponentScan(basePackages = "com.travelpack")  // ✅ Explicitly scan all packages
public class TravelpackApplication {

    public static void main(String[] args) {
        SpringApplication.run(TravelpackApplication.class, args);
    }
}