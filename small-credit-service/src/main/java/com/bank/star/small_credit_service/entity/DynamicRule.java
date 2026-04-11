package com.bank.star.small_credit_service.entity;
import jakarta.persistence.*;

// JPA = Java Persistence API - технология, которая сохраняет Java-объекты в БД
import jakarta.persistence.*;
import java.util.UUID;

// @Entity говорит Spring: "Этот класс нужно сохранять в базу данных как таблицу"
@Entity
// @Table задаёт имя таблицы в БД (если не указать, будет называться dynamic_rule)
@Table(name = "dynamic_rule")
public class DynamicRule {

    // @Id - говорит, что это поле - primary key (главный ключ) в таблице
    @Id
    // @GeneratedValue - значение генерируется автоматически
    // GenerationType.UUID - автоматически создаёт уникальный идентификатор типа UUID
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // @Column - настройки колонки в БД
    // nullable = false - поле не может быть пустым
    @Column(nullable = false)
    private String productName;      // название продукта (например, "Простой кредит")

    @Column(nullable = false)
    private String productId;        // ID продукта (например, "ab138afb-...")

    // length = 2000 - максимальная длина текста (обычный текст)
    @Column(nullable = false, length = 2000)
    private String productText;      // текст рекомендации

    // columnDefinition = "TEXT" - в БД это тип TEXT (очень длинная строка)
    // сюда будем сохранять JSON с правилами (например, [{"query": "USER_OF", ...}])
    @Column(nullable = false, columnDefinition = "TEXT")
    private String ruleJson;

    // Конструктор без параметров - обязателен для JPA
    public DynamicRule() {}

    // Конструктор с параметрами - удобно создавать объект сразу со всеми полями
    public DynamicRule(String productName, String productId, String productText, String ruleJson) {
        this.productName = productName;
        this.productId = productId;
        this.productText = productText;
        this.ruleJson = ruleJson;
    }

    // ========== Геттеры и сеттеры ==========
    // Геттеры нужны, чтобы Spring мог читать поля
    // Сеттеры нужны, чтобы Spring мог заполнять поля из БД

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
}