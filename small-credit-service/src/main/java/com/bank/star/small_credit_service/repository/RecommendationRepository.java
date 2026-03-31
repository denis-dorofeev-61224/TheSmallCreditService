package com.bank.star.small_credit_service.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public class RecommendationRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * Проверяет, использует ли пользователь хотя бы один продукт указанного типа
     */
    public boolean hasProductOfType(String userId, String productType) {
        String sql = """
            SELECT COUNT(*) > 0 
            FROM transaction t 
            JOIN product p ON t.product_id = p.id 
            WHERE t.user_id = ? AND p.type = ?
            """;
        return Boolean.TRUE.equals(jdbcTemplate.queryForObject(sql, Boolean.class, userId, productType));
    }

    /**
     * Проверяет, не использует ли пользователь продукты указанного типа
     */
    public boolean doesNotHaveProductOfType(String userId, String productType) {
        return !hasProductOfType(userId, productType);
    }

    /**
     * Получает сумму пополнений (DEPOSIT) по продуктам указанного типа
     */
    public BigDecimal getSumDepositsByProductType(String userId, String productType) {
        String sql = """
            SELECT COALESCE(SUM(t.amount), 0)
            FROM transaction t
            JOIN product p ON t.product_id = p.id
            WHERE t.user_id = ? 
              AND p.type = ?
              AND t.type = 'DEPOSIT'
            """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class, userId, productType);
    }

    /**
     * Получает сумму трат (WITHDRAW) по продуктам указанного типа
     */
    public BigDecimal getSumWithdrawsByProductType(String userId, String productType) {
        String sql = """
            SELECT COALESCE(SUM(t.amount), 0)
            FROM transaction t
            JOIN product p ON t.product_id = p.id
            WHERE t.user_id = ? 
              AND p.type = ?
              AND t.type = 'WITHDRAW'
            """;
        return jdbcTemplate.queryForObject(sql, BigDecimal.class, userId, productType);
    }
}