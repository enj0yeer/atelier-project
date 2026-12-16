package ru.fa.atelier.controller;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Преобразует типовые исключения приложения в страницы с понятными сообщениями и HTTP-статусами.
 */
@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
/**
     * Обрабатывает ситуацию, когда запрошенная запись не найдена.
     * @param exception исключение отсутствующей записи
     * @param model модель данных страницы ошибки
     * @return имя шаблона ошибки
     */
    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(EntityNotFoundException exception, Model model) {
        model.addAttribute("errorTitle", "Данные не найдены");
        model.addAttribute("errorMessage", "Запрошенная запись отсутствует или больше недоступна.");
        return "error/general";
    }

/**
     * Показывает сообщение о некорректном запросе.
     * @param exception исключение с причиной некорректного запроса
     * @param model модель данных страницы ошибки
     * @return имя шаблона ошибки
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleBadRequest(IllegalArgumentException exception, Model model) {
        model.addAttribute("errorTitle", "Некорректный запрос");
        model.addAttribute("errorMessage", exception.getMessage());
        return "error/general";
    }

/**
     * Обрабатывает конфликт ограничений целостности данных.
     * @param exception исключение нарушения целостности данных
     * @param model модель данных страницы ошибки
     * @return имя шаблона ошибки
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String handleConflict(DataIntegrityViolationException exception, Model model) {
        model.addAttribute("errorTitle", "Конфликт данных");
        model.addAttribute("errorMessage", "Операция конфликтует с уже существующими данными.");
        return "error/general";
    }

/**
     * Возвращает страницу отказа в доступе.
     * @param exception исключение отказа в доступе
     * @param model модель данных страницы ошибки
     * @return имя шаблона ошибки
     */
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public String handleAccessDenied(AccessDeniedException exception, Model model) {
        model.addAttribute("errorTitle", "Доступ запрещён");
        model.addAttribute("errorMessage", "Недостаточно прав для выполнения операции.");
        return "error/general";
    }

/**
     * Записывает подробности неожиданной ошибки в журнал и показывает общее сообщение.
     * @param exception неожиданное исключение
     * @param model модель данных страницы ошибки
     * @return имя шаблона ошибки
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleUnexpected(Exception exception, Model model) {
        log.error("Unexpected error while processing request", exception);
        model.addAttribute("errorTitle", "Не удалось выполнить операцию");
        model.addAttribute("errorMessage", "Произошла внутренняя ошибка. Повторите действие позднее.");
        return "error/general";
    }
}
