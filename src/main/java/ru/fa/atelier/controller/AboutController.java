package ru.fa.atelier.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.fa.atelier.service.ServiceService;

import lombok.RequiredArgsConstructor;

/**
 * Обрабатывает страницы с общей информацией об ателье и проекте.
 */
@Controller
@RequiredArgsConstructor
public class AboutController {
    private final ServiceService serviceService;

/**
     * Показывает главную страницу и передает в шаблон доступные данные.
     * @param model модель данных главной страницы
     * @return имя шаблона главной страницы
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("services", serviceService.findActive().stream().limit(3).toList());
        return "home";
    }

/**
     * Показывает страницу с информацией об авторе проекта.
     * @return имя шаблона страницы об авторе
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
