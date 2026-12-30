package org.cr.gateway.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ApplicationConfig {
    @Bean
    public WebClient getWebClient(@Value("${rental.service.url}") String rentalUrl){
        return WebClient.create(rentalUrl);
    }
}
