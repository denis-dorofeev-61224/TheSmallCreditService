package com.bank.star.small_credit_service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

// Этот класс используется для приёма JSON при создании правила
// POST /rule
public class RuleRequest {

    @JsonProperty("product_name")
    private String productName;      // "Простой кредит"

    @JsonProperty("product_id")
    private String productId;        // "ab138afb-f3ba-4a93-b74f-0fcee86d447f"

    @JsonProperty("product_text")
    private String productText;      // текст рекомендации

    @JsonProperty("rule")
    private List<Map<String, Object>> rule;   // массив запросов (USER_OF, TRANSACTION_SUM_COMPARE и т.д.)

    // Конструктор по умолчанию (нужен для Jackson)
    public RuleRequest() {}

    // Геттеры и сеттеры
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

    public List<Map<String, Object>> getRule() {
        return rule;
    }

    public void setRule(List<Map<String, Object>> rule) {
        this.rule = rule;
    }
}