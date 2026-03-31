package com.bank.star.small_credit_service.rule;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import java.util.Optional;
// Интерфейс для всех правил и  рекомендаций
// Каждая реализация проверяет один конкретный продукт
// Возвращает Optional - если условия выполнены, возвращает продукт, если нет - пустой Optional

public interface RecommendationRuleSet {
    Optional<ProductRecommendation> evaluate(String userId);
}