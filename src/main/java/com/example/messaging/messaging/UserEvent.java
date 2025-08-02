package com.example.messaging.messaging;


import com.example.messaging.config.Config;
import org.springframework.modulith.events.Externalized;

@Externalized(Config.channelName)
public record UserEvent(String firstName, String lastName, String email) {
}