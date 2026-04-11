package com.bank.star.small_credit_service.repository;

import com.bank.star.small_credit_service.entity.DynamicRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

// @Repository говорит Spring: "Этот компонент работает с базой данных"
@Repository
// JpaRepository<EntityType, IdType> - Spring сам сделает все CRUD методы
public interface DynamicRuleRepository extends JpaRepository<DynamicRule, UUID> {

    // Дополнительный метод: удалить правило по productId (не по ID, а по полю productId)
    // Spring по имени метода сам сгенерирует SQL: DELETE FROM dynamic_rule WHERE product_id = ?
    void deleteByProductId(String productId);
}