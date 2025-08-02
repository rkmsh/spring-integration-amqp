package com.example.messaging.config;

import com.example.messaging.messaging.UserEvent;
import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.amqp.dsl.Amqp;
import org.springframework.integration.core.GenericHandler;
import org.springframework.integration.dsl.DirectChannelSpec;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.MessageChannels;
import org.springframework.messaging.MessageChannel;
import org.springframework.web.client.RestClient;


@Configuration
public class Config {

    public static final String channelName = "userMessageChannel";
    public static final String exchangeName = "userExchange";
    public static final String routingKey = "user";
    public static final String queueName = "userQueue";


    @Bean(name = channelName)
    DirectChannelSpec userMessageChannel() {
        return MessageChannels.direct();
    }

    @Bean
    Queue userQueue() {
        return QueueBuilder.durable(queueName).build();
    }

    @Bean
    Exchange userExchange() {
        return ExchangeBuilder.directExchange(exchangeName).build();
    }

    @Bean
    Binding userBinding(Queue userQueue, Exchange userExchange) {
        return BindingBuilder
                .bind(userQueue)
                .to(userExchange)
                .with(routingKey)
                .noargs();
    }



    @Bean
    IntegrationFlow outboundUserFlow(@Qualifier(channelName) MessageChannel messageChannel, AmqpTemplate amqpTemplate) {
        return IntegrationFlow
                .from(messageChannel)
//                .handle((GenericHandler<UserEvent>) (payload, headers) -> {
//                    System.out.println("-------");
//                    System.out.println(payload);
//                    headers.forEach((k, v) -> System.out.println(k + ": " + v));
//                    return payload;
//                })
                .handle(Amqp.outboundAdapter(amqpTemplate).exchangeName(exchangeName).routingKey(routingKey))
                .get();
    }

    @Bean
    RestClient restClient() {
        return RestClient.builder().build();
    }




}

record UserD(String firstName, String lastName, String email) {}