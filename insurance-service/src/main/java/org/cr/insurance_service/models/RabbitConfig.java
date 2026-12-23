package org.cr.insurance_service.models;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String ISSUE_QUEUE = "insurance.requests";
    public static final String RESULT_QUEUE = "insurance.result";
    public static final String FAIL_QUEUE = "insurance.fail";
    public static final String SERVICE_NAME = "insurance";

    @Bean
    public Queue issueQueue() {
        return new Queue(ISSUE_QUEUE, true);
    }

    @Bean
    public Queue resultQueue() {
        return new Queue(RESULT_QUEUE, true);
    }

    @Bean
    public Queue cancelQueue() {
        return new Queue(FAIL_QUEUE, true);
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
