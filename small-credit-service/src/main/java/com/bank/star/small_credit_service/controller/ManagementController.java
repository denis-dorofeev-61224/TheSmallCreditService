package com.bank.star.small_credit_service.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * КОНТРОЛЛЕР ДЛЯ УПРАВЛЕНИЯ СЕРВИСОМ
 * <p>
 * Эндпоинты:
 * - POST /management/clear-caches - сброс кеша
 * - GET /management/info - информация о сервисе
 */
@RestController
@RequestMapping("/management")
public class ManagementController {

    /**
     * POST /management/clear-caches
     * <p>
     * Очищает все закешированные результаты
     * (пока заглушка, т.к. кеш не реализован)
     *
     * @return 200 OK
     */
    @PostMapping("/clear-caches")
    public void clearCaches() {
        // TODO: очистить кеш, когда будет реализован
        // Сейчас просто заглушка для выполнения ТЗ
    }

    /**
     * GET /management/info
     * <p>
     * Возвращает информацию о сервисе
     *
     * @return Map с name и version
     */
    @GetMapping("/info")
    public Map<String, String> getInfo() {
        return Map.of(
                "name", "small-credit-service",
                "version", "0.0.1-SNAPSHOT"
        );
    }
}