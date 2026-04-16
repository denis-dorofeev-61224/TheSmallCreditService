package com.bank.star.small_credit_service.repository;

import com.bank.star.small_credit_service.entity.RuleStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * РЕПОЗИТОРИЙ ДЛЯ РАБОТЫ СО СТАТИСТИКОЙ ПРАВИЛ
 * <p>
 * ЗАЧЕМ НУЖЕН:
 * Предоставляет готовые методы для работы с таблицей rule_stat в БД.
 * Spring Data JPA автоматически реализует все методы этого интерфейса.
 * <p>
 * КАКИЕ МЕТОДЫ ПОЛУЧАЕМ БЕСПЛАТНО (от JpaRepository):
 * <ul>
 *   <li>findAll() - получить статистику для всех правил</li>
 *   <li>findById(id) - найти статистику по ID правила</li>
 *   <li>save(entity) - сохранить или обновить статистику</li>
 *   <li>deleteById(id) - удалить статистику для правила</li>
 *   <li>existsById(id) - проверить, есть ли статистика у правила</li>
 * </ul>
 * <p>
 * ГДЕ ИСПОЛЬЗУЕТСЯ:
 * <ul>
 *   <li>RuleStatsController - для получения всех статистик (GET /rule/stats)</li>
 *   <li>RecommendationService - для увеличения счётчика при срабатывании правила</li>
 *   <li>DynamicRuleController - для удаления статистики при удалении правила</li>
 * </ul>
 */
@Repository
public interface RuleStatRepository extends JpaRepository<RuleStat, String> {

    // НИЧЕГО НЕ ПИШЕМ!
    // Все нужные методы уже есть в JpaRepository
    // String - это тип ID (ruleId имеет тип String)
}