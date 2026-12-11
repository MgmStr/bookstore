package org.example.config;

import org.example.application.BookRepository;
import org.example.domain.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.UUID;

@Configuration
@Profile("!inmemory")
public class DataInitializer {

    @Bean
    CommandLineRunner initBooks(BookRepository bookRepository) {
        return args -> {
            System.out.println(">>> Seeding books...");
            bookRepository.save(new Book(UUID.randomUUID().toString(),
                    "Clean Architecture", "Robert C. Martin", 45.00));
            bookRepository.save(new Book(UUID.randomUUID().toString(),
                    "Spring in Action", "Craig Walls", 75.00));
            bookRepository.save(new Book(UUID.randomUUID().toString(),
                    "Effective Java", "Joshua Bloch", 55.00));
            System.out.println(">>> Books in repository: " + bookRepository.findAll().size());
        };
    }
    @Bean
    CommandLineRunner initUsers(org.example.infrastructure.persistance.UserJpaRepository users,
                                org.springframework.security.crypto.password.PasswordEncoder encoder) {
        return args -> {
            if (!users.existsById("admin")) {
                users.save(new org.example.domain.User(
                        "admin", encoder.encode("password"), org.example.domain.Role.ADMIN));
            }
        };
    }
}