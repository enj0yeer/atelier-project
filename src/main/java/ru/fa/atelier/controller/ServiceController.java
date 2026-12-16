package ru.fa.atelier.controller;

import ru.fa.atelier.service.ServiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Подготавливает данные каталога услуг для веб-страницы.
 */
@Controller
@RequiredArgsConstructor
@RequestMapping("/services")
public class ServiceController {
    private final ServiceService serviceService;

/**
     * Показывает активные услуги каталога.
     * @param model модель данных страницы
     * @return имя шаблона каталога услуг
     */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("services", serviceService.findActive());
        return "services/list";
    }
}
