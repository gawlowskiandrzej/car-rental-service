package org.cr.gateway.model;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultJacksonJavaTypeMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
public class RabbitConfig {

    public static String TOPIC = "rental.exchange";
    public static String REQUEST_QUEUE = "rental.requested";
    public static String CAR_CONFIRMED = "car.confirmed";
    public static String CAR_REJECTED = "car.rejected";
    public static String INSURANCE_CONFIRMED = "insurance.confirmed";
    public static String INSURANCE_REJECTED = "insurance.rejected";

    @Bean
    TopicExchange rentalExchange() {
        return new TopicExchange(TOPIC);
    }

    @Bean
    Declarables gatewayBindings(TopicExchange rentalExchange) {
        var declarables = new ArrayList<Declarable>();
        for (String key : List.of(CAR_CONFIRMED,CAR_REJECTED ,
                INSURANCE_CONFIRMED, INSURANCE_REJECTED)) {
            Queue queue = new Queue("gateway." + key);
            declarables.add(queue);
            declarables.add(BindingBuilder.bind(queue).to(rentalExchange).with(key));
        }
        return new Declarables(declarables);
    }

    @Bean
    public JacksonJsonMessageConverter messageConverter() {
        JacksonJsonMessageConverter converter =
                new JacksonJsonMessageConverter();

        DefaultJacksonJavaTypeMapper typeMapper =
                new DefaultJacksonJavaTypeMapper();

        Map<String, Class<?>> mapping = new HashMap<>();

        mapping.put(
                "org.cr.insurance_service.types.PolicyResponse",
                org.cr.gateway.model.dto.PolicyResponse.class
        );
        mapping.put(
                "org.cr.insurance_service.types.RentalFailResponse",
                org.cr.gateway.model.dto.RentalFailResponse.class
        );

        mapping.put(
                "org.cr.rental_service.models.RentalFailResponse",
                org.cr.gateway.model.dto.RentalFailResponse.class
        );

        mapping.put(
                "org.cr.rental_service.models.dto.CarResponse",
                org.cr.gateway.model.dto.CarResponse.class
        );

        typeMapper.setIdClassMapping(mapping);
        converter.setJavaTypeMapper(typeMapper);

        return converter;
    }
}