package com.example.messaging.data;

import com.example.messaging.messaging.UserEvent;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.apache.catalina.User;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
class MessageService {

    private final UserRepository userRepository;
    private final ApplicationEventPublisher eventPublisher;

    MessageService(UserRepository userRepository, ApplicationEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.eventPublisher = eventPublisher;
    }

   @Transactional
    void saveUser(String firstName, String lastName, String email) {
        eventPublisher.publishEvent(new UserEvent(firstName, lastName, email));
        userRepository.save(new UserInfo().setFirstName(firstName).setLastName(lastName).setEmail(email));
    }
}

interface UserRepository extends JpaRepository<UserInfo, Long> {

}

@Entity
@Table(name = "userinfo")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
class UserInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
}