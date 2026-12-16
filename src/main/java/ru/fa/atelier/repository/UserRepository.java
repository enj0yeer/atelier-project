package ru.fa.atelier.repository;

import ru.fa.atelier.entity.User;
import ru.fa.atelier.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Предоставляет запросы к учетным записям пользователей.
 */
public interface UserRepository extends JpaRepository<User, Long> {
/**
     * Находит учетную запись по email.
     * @param email адрес электронной почты
     * @return пользователь, если он найден
     */
    Optional<User> findByEmail(String email);
/**
     * Проверяет, зарегистрирован ли указанный email.
     * @param email адрес электронной почты
     * @return true, если адрес уже используется
     */
    boolean existsByEmail(String email);
    /**
     * Подсчитывает учетные записи с указанной ролью.
     * @param role роль учетной записи
     * @return количество пользователей с этой ролью
     */
    long countByRole(Role role);
}
