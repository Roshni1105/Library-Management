package com.library.management;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.library.management.model.Book;
import com.library.management.model.Member;
import com.library.management.repository.BookRepository;
import com.library.management.repository.MemberRepository;

@SpringBootApplication
public class LibraryManagementCompleteApplication {
    public static void main(String[] args) {
        SpringApplication.run(LibraryManagementCompleteApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(BookRepository bookRepo, MemberRepository memberRepo) {
        return args -> {
            if (bookRepo.count() == 0) {
                bookRepo.save(new Book("Clean Code", "Robert C. Martin", true));
                bookRepo.save(new Book("Effective Java", "Joshua Bloch", true));
                bookRepo.save(new Book("Spring Boot in Action", "Craig Walls", true));
            }
            if (memberRepo.count() == 0) {
                memberRepo.save(new Member("Alice","alice@example.com"));
                memberRepo.save(new Member("Bob","bob@example.com"));
            }
        };
    }
}
