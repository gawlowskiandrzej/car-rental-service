package org.cr.rental_service.models;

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
    public static final String RENTAL_REQUEST = "rental.requested";
    public static final String FAIL_QUEUE = "insurance.rejected";
    public static final String CAR_REQUEST = "car.request";
    public static final String CAR_COMPENSATION = "car.compensation";
    public static String CAR_CONFIRMED = "car.confirmed";
    public static String CAR_REJECTED = "car.rejected";
    public static final String SERVICE_NAME = "rental";

    @Bean
    Queue carRequestQueue() { return new Queue(CAR_REQUEST); }

    @Bean
    Queue carCompensationQueue() { return new Queue(CAR_COMPENSATION); }

    @Bean
    TopicExchange rentalExchange() {
        return new TopicExchange(TOPIC);
    }

    @Bean
    Binding carRequestBinding(TopicExchange rentalExchange) {
        return BindingBuilder.bind(carRequestQueue()).to(rentalExchange).with(RENTAL_REQUEST);
    }

    @Bean
    Binding carCompensationBinding(TopicExchange rentalExchange) {
        return BindingBuilder.bind(carCompensationQueue()).to(rentalExchange).with(FAIL_QUEUE);
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}