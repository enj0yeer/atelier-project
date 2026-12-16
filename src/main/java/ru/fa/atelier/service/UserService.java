package ru.fa.atelier.service;

import ru.fa.atelier.dto.RegistrationForm;
import ru.fa.atelier.entity.User;
import ru.fa.atelier.entity.Role;

import java.util.List;

/**
 * Определяет операции регистрации, просмотра и администрирования учетных записей.
 */
public interface UserService {
    /**
     * Регистрирует клиента и создает его профиль.
     * @param form данные регистрации
     * @return созданная учетная запись
     */
    User register(RegistrationForm form);
    /**
     * Возвращает все учетные записи для административного просмотра.
     * @return список пользователей
     */
    List<User> findAll();
    /**
     * Назначает пользователю новую роль с проверкой ограничений.
     * @param userId идентификатор пользователя
     * @param role новая роль
     * @param adminEmail email администратора, выполняющего операцию
     */
    void changeRole(Long userId, Role role, String adminEmail);
    /**
     * Удаляет учетную запись при соблюдении ограничений системы.
     * @param userId идентификатор пользователя
     * @param adminEmail email администратора, выполняющего операцию
     */
    void deleteUser(Long userId, String adminEmail);
}
