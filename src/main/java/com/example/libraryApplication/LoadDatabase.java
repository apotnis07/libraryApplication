package com.example.libraryApplication;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoadDatabase {
    
    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatabase(BookRepository bookRepository, RentRepository rentRepository){

        return args -> {
            Book hyperion = bookRepository.save(new Book("Hyperion", "Dan Simmons", 1989));
            Book oldManWar = bookRepository.save(new Book("Old Man's War", "John Scalzi", 2005));

            bookRepository.findAll().forEach(book -> log.info("Preloaded " + book));

            rentRepository.save(new Rent(Status.RENTED, LocalDate.of(2026, 3, 8), false, hyperion));

            rentRepository.findAll().forEach(rent -> log.info("Preloaded " + rent));


        };
    }
    
}
