package org.example.jpql;

import org.flywaydb.core.Flyway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;


@SpringBootApplication
public class JpqlApplication {

    public static void main(String[] args) {
        SpringApplication.run(JpqlApplication.class, args);
    }
}
