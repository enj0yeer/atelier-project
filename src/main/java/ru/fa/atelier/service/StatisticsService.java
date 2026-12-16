package ru.fa.atelier.service;

/**
 * Определяет получение сводных показателей по заказам и пользователям.
 */
public interface StatisticsService {
    /**
     * Возвращает сводные показатели ателье.
     * @return число заказов и пользователей, сумма заказов, сроки выполнения и распределение по статусам
     */
    StatisticsData getSummary();
}
