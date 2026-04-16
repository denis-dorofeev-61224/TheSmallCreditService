package com.bank.star.small_credit_service.controller;

import com.bank.star.small_credit_service.entity.DynamicRule;
import com.bank.star.small_credit_service.entity.RuleStat;
import com.bank.star.small_credit_service.repository.DynamicRuleRepository;
import com.bank.star.small_credit_service.repository.RuleStatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * КОНТРОЛЛЕР ДЛЯ ПОЛУЧЕНИЯ СТАТИСТИКИ СРАБАТЫВАНИЙ ПРАВИЛ
 * <p>
 * ЗАЧЕМ НУЖЕН:
 * Предоставляет REST-эндпоинт для получения статистики по всем динамическим правилам.
 * Используется аналитиками и дизайнерами для оценки эффективности правил.
 * <p>
 * КАК РАБОТАЕТ:
 * <ol>
 *   <li>Загружает все динамические правила из БД (DynamicRuleRepository.findAll())</li>
 *   <li>Загружает всю статистику из БД (RuleStatRepository.findAll())</li>
 *   <li>Для каждого правила ищет его счётчик (если нет статистики - ставит 0)</li>
 *   <li>Возвращает JSON в формате, указанном в ТЗ</li>
 * </ol>
 * <p>
 * ФОРМАТ ОТВЕТА (согласно ТЗ):
 * <pre>
 * {
 *   "stats": [
 *     {
 *       "rule_id": "ab138afb-f3ba-4a93-b74f-0fcee86d447f",
 *       "count": 7
 *     },
 *     {
 *       "rule_id": "147f6a0f-3b91-413b-ab99-87f081d60d5a",
 *       "count": 0
 *     }
 *   ]
 * }
 * </pre>
 * <p>
 * ВАЖНО:
 * - Если у правила ещё не было срабатываний - оно ВСЁ РАВНО присутствует в ответе со значением 0
 * - Это соответствует требованию ТЗ: "правило всё равно должно присутствовать в списке со значением 0"
 */
@RestController
@RequestMapping("/rule")
public class RuleStatsController {

    @Autowired
    private DynamicRuleRepository dynamicRuleRepository;

    @Autowired
    private RuleStatRepository ruleStatRepository;

    /**
     * GET /rule/stats
     * <p>
     * Возвращает статистику срабатываний для ВСЕХ динамических правил
     *
     * @return Map с ключом "stats" и списком объектов, содержащих rule_id и count
     */
    @GetMapping("/stats")
    public Map<String, List<Map<String, Object>>> getStats() {

        // 1. Получаем все динамические правила из БД
        List<DynamicRule> allRules = dynamicRuleRepository.findAll();

        // 2. Получаем всю статистику и превращаем её в Map для быстрого доступа
        //    Ключ = ruleId (productId), Значение = счётчик
        List<RuleStat> allStats = ruleStatRepository.findAll();
        Map<String, Long> statsMap = new HashMap<>();
        for (RuleStat stat : allStats) {
            statsMap.put(stat.getRuleId(), stat.getCount());
        }

        // 3. Формируем ответ для каждого правила
        List<Map<String, Object>> result = new ArrayList<>();

        for (DynamicRule rule : allRules) {
            String ruleId = rule.getProductId();      // берём ID правила

            // Если для этого правила есть статистика - берём её, иначе 0
            Long count = statsMap.getOrDefault(ruleId, 0L);

            // Создаём объект для ответа
            Map<String, Object> statsItem = new HashMap<>();
            statsItem.put("rule_id", ruleId);
            statsItem.put("count", count);

            result.add(statsItem);
        }

        // 4. Возвращаем в формате, который ожидает ТЗ
        return Map.of("stats", result);
    }
}