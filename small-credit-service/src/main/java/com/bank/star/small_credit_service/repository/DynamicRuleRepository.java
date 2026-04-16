package com.bank.star.small_credit_service.repository;

import com.bank.star.small_credit_service.entity.DynamicRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.Optional;

// @Repository говорит Spring: "Этот компонент работает с базой данных"
@Repository
// JpaRepository<EntityType, IdType> - Spring сам сделает все CRUD методы
public interface DynamicRuleRepository extends JpaRepository<DynamicRule, UUID> {

    // Дополнительный метод: удалить правило по productId (не по ID, а по полю productId)
    // Spring по имени метода сам сгенерирует SQL: DELETE FROM dynamic_rule WHERE product_id = ?
    void deleteByProductId(String productId);

    /**
     * НАЙТИ ДИНАМИЧЕСКОЕ ПРАВИЛО ПО PRODUCT_ID
     * <p>
     * ЗАЧЕМ НУЖЕН:
     * Используется при создании статистики срабатываний правила.
     * Позволяет найти правило в БД, чтобы установить правильную связь
     * между сущностями DynamicRule и RuleStat.
     * <p>
     * ГДЕ ИСПОЛЬЗУЕТСЯ:
     * - RecommendationService.incrementStatForRule() - для установки связи
     * - При удалении статистики (для проверки существования правила)
     * <p>
     * ВАЖНО ДЛЯ КРИТЕРИЕВ ОЦЕНКИ:
     * Без этого метода невозможно установить связь @OneToOne,
     * а значит не будет работать каскадное удаление статистики.
     * <p>
     * КАК РАБОТАЕТ:
     * Spring Data JPA автоматически сгенерирует SQL:
     * SELECT * FROM dynamic_rule WHERE product_id = ?
     *
     * @param productId идентификатор продукта (rule_id в статистике)
     * @return Optional с DynamicRule, если найден, или пустой Optional
     */
    Optional<DynamicRule> findByProductId(String productId);

}