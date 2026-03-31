package com.bank.star.small_credit_service.rule;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import com.bank.star.small_credit_service.repository.RecommendationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

// Реализация правил для продукта "Top Saving" (Копилка)
// Проверяет:
// 1. Есть DEBIT-продукт
// 2. Пополнения DEBIT >= 50000₽ ИЛИ пополнения SAVING >= 50000₽
// 3. Пополнения DEBIT > траты DEBIT

@Component
public class TopSavingRule implements RecommendationRuleSet {

    @Autowired
    private RecommendationRepository repository;

    private static final String PRODUCT_ID = "59efc529-2fff-41af-baff-90ccd7402925";
    private static final String PRODUCT_NAME = "Top Saving";
    private static final String PRODUCT_TEXT = "Откройте свою собственную «Копилку» с нашим банком! «Копилка» — это уникальный банковский инструмент, который поможет вам легко и удобно накапливать деньги на важные цели. Больше никаких забытых чеков и потерянных квитанций — всё под контролем!\n\nПреимущества «Копилки»:\n\nНакопление средств на конкретные цели. Установите лимит и срок накопления, и банк будет автоматически переводить определенную сумму на ваш счет.\n\nПрозрачность и контроль. Отслеживайте свои доходы и расходы, контролируйте процесс накопления и корректируйте стратегию при необходимости.\n\nБезопасность и надежность. Ваши средства находятся под защитой банка, а доступ к ним возможен только через мобильное приложение или интернет-банкинг.\n\nНачните использовать «Копилку» уже сегодня и станьте ближе к своим финансовым целям!";

    @Override
    public Optional<ProductRecommendation> evaluate(String userId) {
        // Правило 1: использует хотя бы один продукт с типом DEBIT
        boolean hasDebit = repository.hasProductOfType(userId, "DEBIT");
        if (!hasDebit) return Optional.empty();

        // Правило 2: сумма пополнений DEBIT >= 50000 ИЛИ сумма пополнений SAVING >= 50000
        BigDecimal debitDeposits = repository.getSumDepositsByProductType(userId, "DEBIT");
        BigDecimal savingDeposits = repository.getSumDepositsByProductType(userId, "SAVING");

        boolean condition2 = debitDeposits.compareTo(new BigDecimal("50000")) >= 0
                || savingDeposits.compareTo(new BigDecimal("50000")) >= 0;
        if (!condition2) return Optional.empty();

        // Правило 3: сумма пополнений DEBIT > сумма трат DEBIT
        BigDecimal debitWithdraws = repository.getSumWithdrawsByProductType(userId, "DEBIT");
        if (debitDeposits.compareTo(debitWithdraws) <= 0) return Optional.empty();

        return Optional.of(new ProductRecommendation(PRODUCT_ID, PRODUCT_NAME, PRODUCT_TEXT));
    }
}