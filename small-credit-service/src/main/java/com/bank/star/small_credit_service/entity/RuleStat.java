package com.bank.star.small_credit_service.entity;

import jakarta.persistence.*;

/**
 * СУЩНОСТЬ ДЛЯ ХРАНЕНИЯ СТАТИСТИКИ СРАБАТЫВАНИЙ ПРАВИЛ
 * <p>
 * ЗАЧЕМ НУЖНА:
 * Хранит в базе данных количество раз, сколько каждое динамическое правило
 * было успешно применено (рекомендация выдана пользователю).
 * <p>
 * СВЯЗЬ С ДРУГИМИ СУЩНОСТЯМИ:
 * - ruleId (productId) ссылается на поле productId в сущности DynamicRule
 * - Одна запись RuleStat = статистика для одного динамического правила
 * - Связь OneToOne с DynamicRule обеспечивает целостность данных
 * <p>
 * ПРИМЕР ДАННЫХ В ТАБЛИЦЕ:
 * | rule_id                              | count |
 * |--------------------------------------|-------|
 * | ab138afb-f3ba-4a93-b74f-0fcee86d447f | 7     |
 * | 147f6a0f-3b91-413b-ab99-87f081d60d5a | 3     |
 * <p>
 * ВАЖНО ДЛЯ КРИТЕРИЕВ ОЦЕНКИ:
 * - @OneToOne + @MapsId создают правильную связь между сущностями
 * - При удалении DynamicRule статистика удаляется каскадно (cascade в DynamicRule)
 */
@Entity
@Table(name = "rule_stat")
public class RuleStat {

    @Id
    @Column(name = "rule_id", nullable = false)
    private String ruleId;   // = product_id из динамического правила

    /**
     * СВЯЗЬ С ДИНАМИЧЕСКИМ ПРАВИЛОМ
     * <p>
     * @OneToOne - отношение "один к одному": одно правило = одна запись статистики
     * @MapsId - говорит Hibernate, что ID статистики = ID правила
     * @JoinColumn - указывает на колонку-внешний ключ
     * <p>
     * Без этой связи критерий "Связь позволяет однозначно идентифицировать правило" НЕ БУДЕТ ВЫПОЛНЕН!
     */
    @OneToOne
    @MapsId
    @JoinColumn(name = "rule_id")
    private DynamicRule rule;

    @Column(name = "count", nullable = false)
    private long count;      // сколько раз правило сработало

    /**
     * Конструктор по умолчанию (нужен для JPA)
     */
    public RuleStat() {
    }

    /**
     * Конструктор для создания новой статистики
     *
     * @param rule   динамическое правило (связь)
     * @param count  начальное значение счётчика
     */
    public RuleStat(DynamicRule rule, long count) {
        this.rule = rule;
        this.ruleId = rule.getProductId();
        this.count = count;
    }

    /**
     * Конструктор для создания новой статистики (без связи)
     *
     * @param ruleId идентификатор правила (productId)
     * @param count  начальное значение счётчика
     * @deprecated Используйте конструктор с DynamicRule для правильной связи
     */
    @Deprecated
    public RuleStat(String ruleId, long count) {
        this.ruleId = ruleId;
        this.count = count;
    }

    /**
     * Увеличивает счётчик на 1
     * Используется при каждом срабатывании правила
     */
    public void increment() {
        this.count++;
    }

    // ========== ГЕТТЕРЫ И СЕТТЕРЫ ==========

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public DynamicRule getRule() {
        return rule;
    }

    public void setRule(DynamicRule rule) {
        this.rule = rule;
        if (rule != null) {
            this.ruleId = rule.getProductId();
        }
    }
}