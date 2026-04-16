package com.bank.star.small_credit_service.controller;

import com.bank.star.small_credit_service.dto.RecommendationResponse;
import com.bank.star.small_credit_service.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * КОНТРОЛЛЕР ДЛЯ РАБОТЫ С РЕКОМЕНДАЦИЯМИ
 * <p>
 * ОБРАБАТЫВАЕТ:
 * <ul>
 *   <li>GET /recommendation/{user_id} - получение рекомендаций для пользователя (JSON)</li>
 *   <li>GET /recommend?name=... - получение рекомендаций для Telegram-бота (текст)</li>
 * </ul>
 * <p>
 * ФОРМАТ ОТВЕТА ДЛЯ /recommendation/{user_id} (по ТЗ):
 * <pre>
 * {
 *   "user_id": "123",
 *   "recommendations": [
 *     {"id": "...", "name": "...", "text": "..."}
 *   ]
 * }
 * </pre>
 * <p>
 * ФОРМАТ ОТВЕТА ДЛЯ /recommend (для бота):
 * <pre>
 * Здравствуйте, Иван Петров!
 * Новые продукты для вас:
 * - Invest 500: Откройте свой путь...
 * - Простой кредит: Откройте мир выгодных кредитов...
 * </pre>
 *
 * @author Star Bank Team
 * @version 2.0
 */
@RestController
@RequestMapping("/recommendation")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    /**
     * GET /recommendation/{user_id}
     * <p>
     * Возвращает JSON-список рекомендаций для пользователя
     * Используется основным сервисом и для отладки
     *
     * @param userId идентификатор пользователя (UUID из таблицы users)
     * @return RecommendationResponse объект с userId и списком рекомендаций
     */
    @GetMapping("/{user_id}")
    public RecommendationResponse getRecommendations(@PathVariable("user_id") String userId) {
        return recommendationService.getRecommendations(userId);
    }

    /**
     * GET /recommend?name={username}
     * <p>
     * Эндпоинт для Telegram-бота
     * Возвращает текст с рекомендациями для отправки в Telegram
     * <p>
     * ПРИНЦИП РАБОТЫ:
     * <ol>
     *   <li>Принимает имя пользователя из запроса бота</li>
     *   <li>Ищет пользователя в БД по имени (TODO: реализовать поиск)</li>
     *   <li>Получает рекомендации через RecommendationService</li>
     *   <li>Форматирует в читаемый текст</li>
     *   <li>Возвращает строку для Telegram-бота</li>
     * </ol>
     *
     * @param name имя пользователя (из Telegram-сообщения)
     * @return текст для отправки в Telegram
     */
    @GetMapping("/recommend")
    public String recommendForBot(@RequestParam String name) {
        // TODO: Реальный поиск пользователя по имени в БД
        // TODO: Форматирование рекомендаций в текст
        return "Здравствуйте, " + name + "!\nНовые продукты для вас:\n(пока заглушка)";
    }
}