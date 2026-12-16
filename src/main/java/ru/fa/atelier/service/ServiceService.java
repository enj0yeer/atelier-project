package ru.fa.atelier.service;

import ru.fa.atelier.dto.ServiceForm;
import ru.fa.atelier.entity.Service;

import java.util.List;

/**
 * Определяет операции просмотра и администрирования услуг ателье.
 */
public interface ServiceService {
    /**
     * Возвращает услуги, доступные в каталоге.
     * @return активные услуги
     */
    List<Service> findActive();
    /**
     * Находит услугу по идентификатору.
     * @param id идентификатор услуги
     * @return найденная услуга
     */
    Service findById(Long id);
    /**
     * Создает новую услугу.
     * @param form данные услуги
     * @return сохраненная услуга
     */
    Service create(ServiceForm form);
    /**
     * Обновляет данные услуги.
     * @param id идентификатор услуги
     * @param form новые данные
     * @return обновленная услуга
     */
    Service update(Long id, ServiceForm form);
    /**
     * Скрывает услугу из активного каталога.
     * @param id идентификатор услуги
     */
    void deactivate(Long id);
}
