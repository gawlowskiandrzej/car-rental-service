package org.cr.insurance_service.models;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static String TOPIC = "rental.exchange";
    public static final String SERVICE_NAME = "insurance";

    public static final String RENTAL_REQUEST = "rental.requested";
    public static final String FAIL_QUEUE = "car.rejected";
    public static final String INSURANCE_REQUEST = "insurance.request";
    public static final String INSURANCE_COMPENSATION = "insurance.compensation";

    public static String INSURANCE_CONFIRMED = "insurance.confirmed";
    public static String INSURANCE_REJECTED = "insurance.rejected";

    @Bean
    Queue insuranceRequestQueue() { return new Queue(INSURANCE_REQUEST); }

    @Bean
    Queue insuranceCompensationQueue() { return new Queue(INSURANCE_COMPENSATION); }

    @Bean
    TopicExchange rentalExchange() {
        return new TopicExchange(TOPIC);
    }

    @Bean
    Binding carRequestBinding(TopicExchange rentalExchange) {
        return BindingBuilder.bind(insuranceRequestQueue()).to(rentalExchange).with(RENTAL_REQUEST);
    }

    @Bean
    Binding carCompensationBinding(TopicExchange rentalExchange) {
        return BindingBuilder.bind(insuranceCompensationQueue()).to(rentalExchange).with(FAIL_QUEUE);
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
