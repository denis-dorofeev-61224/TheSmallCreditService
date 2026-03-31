package com.bank.star.small_credit_service.rule;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import com.bank.star.small_credit_service.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;


// Реализация правил для продукта "Простой кредит"
// Проверяет:
// 1. НЕТ CREDIT-продуктов
// 2. Пополнения DEBIT > траты DEBIT
// 3. Траты DEBIT > 100000₽
@Component
public class SimpleCreditRule implements RecommendationRuleSet {

    @Autowired
    private RecommendationRepository repository;

    private static final String PRODUCT_ID = "ab138afb-f3ba-4a93-b74f-0fcee86d447f";
    private static final String PRODUCT_NAME = "Простой кредит";
    private static final String PRODUCT_TEXT = "Откройте мир выгодных кредитов с нами!\n\nИщете способ быстро и без лишних хлопот получить нужную сумму? Тогда наш выгодный кредит — именно то, что вам нужно! Мы предлагаем низкие процентные ставки, гибкие условия и индивидуальный подход к каждому клиенту.\n\nПочему выбирают нас:\n\nБыстрое рассмотрение заявки. Мы ценим ваше время, поэтому процесс рассмотрения заявки занимает всего несколько часов.\n\nУдобное оформление. Подать заявку на кредит можно онлайн на нашем сайте или в мобильном приложении.\n\nШирокий выбор кредитных продуктов. Мы предлагаем кредиты на различные цели: покупку недвижимости, автомобиля, образование, лечение и многое другое.\n\nНе упустите возможность воспользоваться выгодными условиями кредитования от нашей компании!";

    @Override
    public Optional<ProductRecommendation> evaluate(String userId) {
        // Правило 1: не использует продукты с типом CREDIT
        boolean hasNoCredit = repository.doesNotHaveProductOfType(userId, "CREDIT");
        if (!hasNoCredit) return Optional.empty();

        // Правило 2: сумма пополнений DEBIT > сумма трат DEBIT
        BigDecimal debitDeposits = repository.getSumDepositsByProductType(userId, "DEBIT");
        BigDecimal debitWithdraws = repository.getSumWithdrawsByProductType(userId, "DEBIT");

        if (debitDeposits.compareTo(debitWithdraws) <= 0) return Optional.empty();

        // Правило 3: сумма трат DEBIT > 100000
        if (debitWithdraws.compareTo(new BigDecimal("100000")) <= 0) return Optional.empty();

        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}