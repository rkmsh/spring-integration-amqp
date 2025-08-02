package com.example.messaging.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
public class ListenerService {

    //@ApplicationModuleListener
    void userCreated(UserEvent user) {
        log.warn("User created: firstName ={}, lastName ={}, email ={}", user.firstName(), user.lastName(), user.email());
    }
}
