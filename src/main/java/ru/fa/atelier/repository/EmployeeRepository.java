package ru.fa.atelier.repository;

import ru.fa.atelier.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Предоставляет запросы к профилям сотрудников ателье.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
/**
     * Возвращает активные профили сотрудников по алфавиту.
     * @return список активных сотрудников
     */
    List<Employee> findAllByActiveTrueOrderByFullNameAsc();
/**
     * Находит профиль сотрудника по email учетной записи.
     * @param email адрес электронной почты пользователя
     * @return профиль сотрудника, если он найден
     */
    Optional<Employee> findByUser_Email(String email);
}
