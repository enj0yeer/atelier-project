package ru.fa.atelier.controller;

import ru.fa.atelier.dto.RegistrationForm;
import ru.fa.atelier.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Обрабатывает вход и регистрацию клиентских учетных записей.
 */
@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    /**
     * Показывает форму входа.
     * @return имя шаблона входа
     */
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    /**
     * Показывает форму регистрации и подготавливает модель страницы.
     * @param model модель данных страницы
     * @return имя шаблона регистрации
     */
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registrationForm", new RegistrationForm());
        return "auth/register";
    }

    /**
     * Проверяет данные регистрации и создает учетную запись клиента.
     * @param registrationForm данные регистрации
     * @param bindingResult результаты проверки формы
     * @param model модель данных страницы
     * @return имя шаблона регистрации или адрес перенаправления после успеха
     */
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute RegistrationForm registrationForm,
                           BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }
        try {
            userService.register(registrationForm);
            return "redirect:/login?registered";
        } catch (IllegalArgumentException exception) {
            model.addAttribute("registrationError", exception.getMessage());
            return "auth/register";
        }
    }
}
