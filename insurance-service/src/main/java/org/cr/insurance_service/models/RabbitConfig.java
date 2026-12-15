package org.cr.insurance_service.models;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String ISSUE_QUEUE = "insurance.requests";
    public static final String CANCEL_QUEUE = "insurance.cancel";

    @Bean
    public Queue issueQueue() {
        return new Queue(ISSUE_QUEUE, true);
    }

    @Bean
    public Queue cancelQueue() {
        return new Queue(CANCEL_QUEUE, true);
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
