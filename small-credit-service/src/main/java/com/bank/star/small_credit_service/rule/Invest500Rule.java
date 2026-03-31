package com.bank.star.small_credit_service.rule;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import com.bank.star.small_credit_service.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

// Реализация правил для продукта "Invest 500"
// Проверяет 3 условия:
// 1. У пользователя есть DEBIT-продукт
// 2. У пользователя НЕТ INVEST-продуктов
// 3. Сумма пополнений по SAVING > 1000₽
// Если все условия выполнены - возвращает рекомендацию Invest 500



@Component
public class Invest500Rule implements RecommendationRuleSet {

    @Autowired
    private RecommendationRepository repository;

    private static final String PRODUCT_ID = "147f6a0f-3b91-413b-ab99-87f081d60d5a";
    private static final String PRODUCT_NAME = "Invest 500";
    private static final String PRODUCT_TEXT = "Откройте свой путь к успеху с индивидуальным инвестиционным счетом (ИИС) от нашего банка! Воспользуйтесь налоговыми льготами и начните инвестировать с умом. Пополните счет до конца года и получите выгоду в виде вычета на взнос в следующем налоговом периоде. Не упустите возможность разнообразить свой портфель, снизить риски и следить за актуальными рыночными тенденциями. Откройте ИИС сегодня и станьте ближе к финансовой независимости!Ловите момент!";

    @Override
    public Optional<ProductRecommendation> evaluate(String userId) {
        // Правило 1: использует хотя бы один продукт с типом DEBIT
        boolean hasDebit = repository.hasProductOfType(userId, "DEBIT");
        if (!hasDebit) return Optional.empty();

        // Правило 2: не использует продукты с типом INVEST
        boolean hasNoInvest = repository.doesNotHaveProductOfType(userId, "INVEST");
        if (!hasNoInvest) return Optional.empty();

        // Правило 3: сумма пополнений продуктов с типом SAVING > 1000
        BigDecimal savingDeposits = repository.getSumDepositsByProductType(userId, "SAVING");
        if (savingDeposits.compareTo(new BigDecimal("1000")) <= 0) return Optional.empty();

        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}