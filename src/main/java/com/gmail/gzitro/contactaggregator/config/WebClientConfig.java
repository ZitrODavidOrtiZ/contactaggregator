package com.gmail.gzitro.contactaggregator.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    private static final String BEARER_PREFIX = "Bearer ";

    @Value("${api.contacts.base-url}")
    private String baseUrl;

    @Value("${api.contacts.token}")
    private String token;

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        return builder
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, BEARER_PREFIX + token)
                .build();
    }
}
