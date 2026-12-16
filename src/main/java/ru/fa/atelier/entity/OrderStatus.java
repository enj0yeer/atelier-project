package ru.fa.atelier.entity;

/**
 * Этапы обработки заказа в ателье: от регистрации до выдачи клиенту.
 */
public enum OrderStatus {
    NEW,
    IN_PROGRESS,
    READY,
    ISSUED
}
