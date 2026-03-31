package com.bank.star.small_credit_service.service;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import com.bank.star.small_credit_service.dto.RecommendationResponse;
import com.bank.star.small_credit_service.rule.RecommendationRuleSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
// Сервис, который собирает все рекомендации для пользователя
//
// Как работает:
// 1. Получает список всех правил (Invest500Rule, TopSavingRule, SimpleCreditRule)
// 2. Для каждого правила вызывает evaluate(userId)
// 3. Если правило вернуло продукт (не пустой Optional) - добавляет его в список
// 4. Формирует ответ с userId и списком подходящих продуктов
//
// Зачем нам это: централизованно обрабатывает все рекомендации,
// не нужно знать какие именно правила существуют - Spring сам их найдет
// и подставит (это называется Dependency Injection)

@Service
public class RecommendationService {

    @Autowired
    private List<RecommendationRuleSet> rules;

    public RecommendationResponse getRecommendations(String userId) {
        List<ProductRecommendation> recommendations = rules.stream()
                .flatMap(rule -> rule.evaluate(userId).stream())
                .collect(Collectors.toList());

        return new RecommendationResponse(userId, recommendations);
    }
}