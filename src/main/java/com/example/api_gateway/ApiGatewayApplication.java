package com.example.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ApiGatewayApplication {

    @Bean
    @LoadBalanced  // 👈 Enables Eureka-based service discovery and load balancing
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

}
