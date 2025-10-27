package com.company.hrms.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.payroll}")
    private String payrollQueue;

    @Value("${rabbitmq.exchange.payroll}")
    private String payrollExchange;

    @Value("${rabbitmq.routingkey.payroll}")
    private String payrollRoutingKey;

    @Bean
    public Queue payrollQueue() {
        return new Queue(payrollQueue, true); // durable = true
    }

    @Bean
    public TopicExchange payrollExchange() {
        return new TopicExchange(payrollExchange);
    }

    @Bean
    public Binding payrollBinding() {
        return BindingBuilder
                .bind(payrollQueue())
                .to(payrollExchange())
                .with(payrollRoutingKey);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
