package ru.fa.atelier.service;

import ru.fa.atelier.dto.OrderForm;
import ru.fa.atelier.entity.Order;
import ru.fa.atelier.entity.OrderStatus;
import ru.fa.atelier.entity.Role;

import java.util.List;

/**
 * Определяет операции создания, поиска, обработки и удаления заказов.
 */
public interface OrderService {
    /**
     * Создает заказ от имени клиента.
     * @param email email учетной записи клиента
     * @param form данные формы заказа
     * @return сохраненный заказ
     */
    Order createForClient(String email, OrderForm form);
    /**
     * Возвращает заказы клиента с примененными фильтрами и сортировкой.
     * @param email email клиента
     * @param status статус для фильтрации или null
     * @param search строка поиска
     * @param sortBy ключ сортировки
     * @return список заказов клиента
     */
    List<Order> findForClient(String email, OrderStatus status, String search, String sortBy);
    /**
     * Возвращает общий список заказов с фильтрами и сортировкой.
     * @param status статус для фильтрации или null
     * @param search строка поиска
     * @param sortBy ключ сортировки
     * @return список заказов
     */
    List<Order> findAll(OrderStatus status, String search, String sortBy);
    /**
     * Изменяет статус с учетом роли исполнителя и правил перехода.
     * @param orderId идентификатор заказа
     * @param status новый статус
     * @param actorEmail email пользователя, меняющего статус
     * @param actorRole роль пользователя
     */
    void changeStatus(Long orderId, OrderStatus status, String actorEmail, Role actorRole);
    /**
     * Удаляет заказ и связанные с ним позиции.
     * @param orderId идентификатор заказа
     */
    void delete(Long orderId);
}
