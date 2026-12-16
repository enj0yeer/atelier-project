package ru.fa.atelier.repository;

import ru.fa.atelier.entity.Order;
import ru.fa.atelier.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;

/**
 * Предоставляет запросы к заказам, в том числе поиск и выборки по клиенту, исполнителю и статусу.
 */
public interface OrderRepository extends JpaRepository<Order, Long> {
/**
     * Проверяет, есть ли заказы у клиента.
     * @param clientId идентификатор клиента
     * @return true, если у клиента есть хотя бы один заказ
     */
    boolean existsByClient_Id(Long clientId);
/**
     * Проверяет, назначены ли заказы сотруднику.
     * @param employeeId идентификатор сотрудника
     * @return true, если назначен хотя бы один заказ
     */
    boolean existsByEmployee_Id(Long employeeId);
    @EntityGraph(attributePaths = {"client", "employee", "items", "items.service"})
/**
     * Возвращает заказы от новых к старым.
     * @return список заказов
     */
    List<Order> findAllByOrderByOrderDateDesc();

    @EntityGraph(attributePaths = {"client", "items", "items.service"})
/**
     * Возвращает заказы клиента от новых к старым.
     * @param email email учетной записи клиента
     * @return список заказов клиента
     */
    List<Order> findAllByClient_User_EmailOrderByOrderDateDesc(String email);

    @EntityGraph(attributePaths = {"client", "employee", "items", "items.service"})
    @Query("select distinct o from AtelierOrder o join o.client c left join o.items i left join i.service s " +
           "where (:status is null or o.status = :status) " +
           "and (:search = '' or lower(c.fullName) like lower(concat('%', :search, '%')) " +
           "or lower(s.name) like lower(concat('%', :search, '%')) " +
           "or lower(coalesce(o.note, '')) like lower(concat('%', :search, '%'))) ")
/**
     * Ищет все заказы по статусу и тексту с заданной сортировкой.
     * @param status статус для фильтрации или null
     * @param search текст поиска
     * @param sort порядок сортировки
     * @return найденные заказы
     */
    List<Order> searchAll(@Param("status") OrderStatus status, @Param("search") String search, Sort sort);

    @EntityGraph(attributePaths = {"client", "items", "items.service"})
    @Query("select distinct o from AtelierOrder o join o.client c left join o.items i left join i.service s " +
           "where c.user.email = :email and (:status is null or o.status = :status) " +
           "and (:search = '' or lower(s.name) like lower(concat('%', :search, '%')) " +
           "or lower(coalesce(o.note, '')) like lower(concat('%', :search, '%')))")
/**
     * Ищет заказы указанного клиента по статусу и тексту.
     * @param email email учетной записи клиента
     * @param status статус для фильтрации или null
     * @param search текст поиска
     * @param sort порядок сортировки
     * @return найденные заказы клиента
     */
    List<Order> searchForClient(@Param("email") String email,
                                @Param("status") OrderStatus status,
                                @Param("search") String search,
                                Sort sort);

    /**
     * Подсчитывает заказы с указанным статусом.
     * @param status статус заказа
     * @return количество заказов с этим статусом
     */
    long countByStatus(OrderStatus status);

    /**
     * Рассчитывает общую стоимость всех заказов.
     * @return сумма стоимости всех заказов
     */
    @Query("select coalesce(sum(o.totalPrice), 0) from AtelierOrder o")
    BigDecimal calculateTotalRevenue();

/**
     * Возвращает заказы с заполненным временем завершения.
     * @return завершенные заказы
     */
    List<Order> findAllByCompletedAtIsNotNull();
}
