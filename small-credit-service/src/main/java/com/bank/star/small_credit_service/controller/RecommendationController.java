package com.bank.star.small_credit_service.controller;

import com.bank.star.small_credit_service.dto.RecommendationResponse;
import com.bank.star.small_credit_service.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// Контроллер для REST API рекомендаций
// Обрабатывает GET-запросы по адресу /recommendation/{user_id}
//
// Как работает:
// 1. Получает user_id из URL (например, /recommendation/123)
// 2. Передает его в RecommendationService
// 3. Возвращает JSON-ответ с id пользователя и списком рекомендаций
//
// Формат ответа строго по ТЗ:
// {
//   "user_id": "123",
//   "recommendations": [
//     {"id": "...", "name": "...", "text": "..."}
//   ]
// }
//
// Если рекомендаций нет - массив recommendations пустой

@RestController
@RequestMapping("/recommendation")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/{user_id}")
    public RecommendationResponse getRecommendations(@PathVariable("user_id") String userId) {
        return recommendationService.getRecommendations(userId);
    }
}