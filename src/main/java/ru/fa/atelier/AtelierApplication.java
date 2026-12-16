package ru.fa.atelier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Запускает веб-приложение ателье на Spring Boot.
 */
@SpringBootApplication
public class AtelierApplication {
    /** Запускает приложение и передает управление Spring Boot.
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        SpringApplication.run(AtelierApplication.class, args);
    }
}
