package com.example.operations.Config;

// import org.springframework.beans.factory.BeanRegistrarDslMarker;

// import java.net.http.HttpHeaders;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    
    @Bean
    @LoadBalanced // Resolves service names to actual instances using Eureka
    WebClient.Builder builder(){
        return WebClient.builder();
    }

    @Bean
    WebClient client(){
        return builder().build();
    }
}
