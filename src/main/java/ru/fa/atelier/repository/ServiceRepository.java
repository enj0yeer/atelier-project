package ru.fa.atelier.repository;

import ru.fa.atelier.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Предоставляет запросы к каталогу услуг.
 */
public interface ServiceRepository extends JpaRepository<Service, Long> {
/**
     * Возвращает активные услуги в алфавитном порядке.
     * @return список активных услуг
     */
    List<Service> findAllByActiveTrueOrderByNameAsc();
/**
     * Проверяет наличие услуги с таким названием без учета регистра.
     * @param name название для проверки
     * @return true, если название уже используется
     */
    boolean existsByNameIgnoreCase(String name);
}
