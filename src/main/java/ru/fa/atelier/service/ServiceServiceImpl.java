package ru.fa.atelier.service;

import ru.fa.atelier.dto.ServiceForm;
import jakarta.persistence.EntityNotFoundException;
import ru.fa.atelier.entity.Service;
import ru.fa.atelier.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Реализует получение, создание, изменение и деактивацию услуг.
 */
@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceServiceImpl implements ServiceService {
    private final ServiceRepository serviceRepository;

/**
     * Возвращает активные услуги, доступные в каталоге.
     * @return список активных услуг
     */
    @Override
    @Transactional(readOnly = true)
    public List<Service> findActive() {
        return serviceRepository.findAllByActiveTrueOrderByNameAsc();
    }

/**
     * Находит услугу по идентификатору.
     * @param id идентификатор услуги
     * @return найденная услуга
     */
    @Override
    @Transactional(readOnly = true)
    public Service findById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Услуга не найдена"));
    }

/**
     * Создает услугу после проверки ее названия.
     * @param form данные новой услуги
     * @return сохраненная услуга
     */
    @Override
    @Transactional
    public Service create(ServiceForm form) {
        String name = requireName(form);
        if (serviceRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Услуга с таким названием уже существует");
        }
        Service service = new Service();
        applyForm(service, form);
        service.setActive(true);
        return serviceRepository.save(service);
    }

/**
     * Обновляет данные существующей услуги.
     * @param id идентификатор услуги
     * @param form новые данные услуги
     * @return обновленная услуга
     */
    @Override
    @Transactional
    public Service update(Long id, ServiceForm form) {
        Service service = findById(id);
        String name = requireName(form);
        if (serviceRepository.existsByNameIgnoreCase(name) && !name.equalsIgnoreCase(service.getName())) {
            throw new IllegalArgumentException("Услуга с таким названием уже существует");
        }
        applyForm(service, form);
        return serviceRepository.save(service);
    }

/**
     * Исключает услугу из активного каталога.
     * @param id идентификатор услуги
     */
    @Override
    @Transactional
    public void deactivate(Long id) {
        Service service = findById(id);
        service.setActive(false);
        serviceRepository.save(service);
    }

    private String requireName(ServiceForm form) {
        String name = form.getName() == null ? "" : form.getName().trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Название услуги не может быть пустым");
        }
        return name;
    }

    private void applyForm(Service service, ServiceForm form) {
        service.setName(requireName(form));
        service.setDescription(form.getDescription());
        service.setPrice(form.getPrice());
    }
}
