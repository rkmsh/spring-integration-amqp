package com.example.messaging.messaging;

import com.example.messaging.config.Config;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.amqp.dsl.Amqp;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.core.GenericHandler;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.messaging.MessageHeaders;

import java.util.function.BiConsumer;

@EnableIntegration
@Configuration
public class ExternalListener {

    @Bean
    IntegrationFlow inboundUserFlow(ConnectionFactory connectionFactory) {

        return IntegrationFlow
                .from(Amqp.inboundAdapter(connectionFactory, Config.queueName))
                .handle(new GenericHandler<byte[]>() {

                    @Override
                    public Object handle(byte[] payload, MessageHeaders headers) {
                        headers.forEach(new BiConsumer<String, Object>() {
                            @Override
                            public void accept(String s, Object o) {
                                System.out.println(s + "====" + o);
                            }
                        });
                        return null;
                    }
                }).get();

    }
}
