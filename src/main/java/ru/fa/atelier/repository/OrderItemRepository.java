package ru.fa.atelier.repository;

import ru.fa.atelier.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Предоставляет стандартные операции хранения позиций заказа.
 */
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
