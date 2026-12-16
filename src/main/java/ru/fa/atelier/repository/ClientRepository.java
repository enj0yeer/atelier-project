package ru.fa.atelier.repository;

import ru.fa.atelier.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Предоставляет запросы к профилям клиентов.
 */
public interface ClientRepository extends JpaRepository<Client, Long> {
/**
     * Находит профиль клиента по email связанной учетной записи.
     * @param email адрес электронной почты пользователя
     * @return профиль клиента, если он найден
     */
    Optional<Client> findByUser_Email(String email);
}
