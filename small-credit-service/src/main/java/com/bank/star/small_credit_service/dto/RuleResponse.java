package com.bank.star.small_credit_service.dto;

import java.util.List;
import java.util.Map;
import java.util.UUID;

// Этот класс используется для ответа при получении правил
// GET /rule
public class RuleResponse {

    private UUID id;                         // сгенерированный ID правила
    private String productName;
    private String productId;
    private String productText;
    private List<Map<String, Object>> rule;  // массив запросов

    public RuleResponse() {}

    // Геттеры и сеттеры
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

    public List<Map<String, Object>> getRule() {
        return rule;
    }

    public void setRule(List<Map<String, Object>> rule) {
        this.rule = rule;
    }
}