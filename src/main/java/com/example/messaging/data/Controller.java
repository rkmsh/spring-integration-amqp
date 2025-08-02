package com.example.messaging.data;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
class Controller {

    private final MessageService messageService;

    Controller(MessageService messageService) {
        this.messageService = messageService;
    }


    @PostMapping("/saveuser")
    ResponseEntity<?> saveUser(@RequestBody UserDetail user) {
        messageService.saveUser(user.firstName(), user.lastName(),  user.email());
        return ResponseEntity.ok().body(Map.of("message", "save successful"));
    }
}

record UserDetail(String firstName, String lastName, String email) {}
