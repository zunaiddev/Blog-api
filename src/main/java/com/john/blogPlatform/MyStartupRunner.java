package com.john.blogPlatform;

import com.john.blogPlatform.domain.entity.User;
import com.john.blogPlatform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MyStartupRunner implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        String email = "user@test.com";
        String password = "john123";

        System.out.println();

        userRepository.findByEmail(email)
                .orElseGet(() ->
                        userRepository.save(
                                User.builder()
                                        .email(email)
                                        .password(encoder.encode(password))
                                        .build()
                        )
                );

        System.out.println("Demo User \nemail: " + email + "\npassword: " + password);
    }
}
