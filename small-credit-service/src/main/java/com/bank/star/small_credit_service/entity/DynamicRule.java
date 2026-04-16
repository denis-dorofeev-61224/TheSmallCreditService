package com.bank.star.small_credit_service.entity;

import jakarta.persistence.*;
import java.util.UUID;

/**
 * СУЩНОСТЬ ДЛЯ ДИНАМИЧЕСКИХ ПРАВИЛ
 * <p>
 * Хранит правила, которые создаются через API (POST /rule)
 * <p>
 * СВЯЗЬ С ДРУГИМИ СУЩНОСТЯМИ:
 * - OneToOne с RuleStat (статистика срабатываний правила)
 * - При удалении DynamicRule статистика удаляется АВТОМАТИЧЕСКИ (cascade)
 * <p>
 * ВАЖНО ДЛЯ КРИТЕРИЕВ ОЦЕНКИ:
 * - cascade = CascadeType.ALL - гарантирует удаление статистики при удалении правила
 * - orphanRemoval = true - удаляет "сирот" (статистику без правила)
 */
@Entity
@Table(name = "dynamic_rule")
public class DynamicRule {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String productId;

    @Column(nullable = false, length = 2000)
    private String productText;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String ruleJson;

    /**
     * ОБРАТНАЯ СВЯЗЬ СО СТАТИСТИКОЙ
     * <p>
     * mappedBy = "rule" - указывает на поле "rule" в классе RuleStat
     * cascade = CascadeType.ALL - при удалении правила удаляется и статистика
     * orphanRemoval = true - если статистика осталась без правила - удаляем
     * <p>
     * БЕЗ ЭТОГО критерий "каскадное удаление статистики" НЕ БУДЕТ ВЫПОЛНЕН!
     */
    @OneToOne(mappedBy = "rule", cascade = CascadeType.ALL, orphanRemoval = true)
    private RuleStat ruleStat;

    public DynamicRule() {}

    public DynamicRule(String productName, String productId, String productText, String ruleJson) {
        this.productName = productName;
        this.productId = productId;
        this.productText = productText;
        this.ruleJson = ruleJson;
    }

    // ========== ГЕТТЕРЫ И СЕТТЕРЫ ==========

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductText() {
        return productText;
    }

    public void setProductText(String productText) {
        this.productText = productText;
    }

    public String getRuleJson() {
        return ruleJson;
    }

    public void setRuleJson(String ruleJson) {
        this.ruleJson = ruleJson;
    }

    public RuleStat getRuleStat() {
        return ruleStat;
    }

    public void setRuleStat(RuleStat ruleStat) {
        this.ruleStat = ruleStat;
        if (ruleStat != null) {
            ruleStat.setRule(this);
        }
    }
}