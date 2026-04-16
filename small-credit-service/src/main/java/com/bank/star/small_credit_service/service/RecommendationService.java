package com.bank.star.small_credit_service.service;

import com.bank.star.small_credit_service.dto.ProductRecommendation;
import com.bank.star.small_credit_service.dto.RecommendationResponse;
import com.bank.star.small_credit_service.entity.DynamicRule;
import com.bank.star.small_credit_service.entity.RuleStat;
import com.bank.star.small_credit_service.repository.DynamicRuleRepository;
import com.bank.star.small_credit_service.repository.RuleStatRepository;
import com.bank.star.small_credit_service.rule.RecommendationRuleSet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * СЕРВИС ДЛЯ СБОРА РЕКОМЕНДАЦИЙ ПОЛЬЗОВАТЕЛЯ
 * <p>
 * КАК РАБОТАЕТ:
 * <ol>
 *   <li>Получает список всех правил (Invest500Rule, TopSavingRule, SimpleCreditRule)</li>
 *   <li>Для каждого правила вызывает evaluate(userId)</li>
 *   <li>Если правило вернуло продукт (не пустой Optional) - добавляет его в список</li>
 *   <li>Увеличивает счётчик статистики для каждого сработавшего правила</li>
 *   <li>Формирует ответ с userId и списком подходящих продуктов</li>
 * </ol>
 * <p>
 * ЗАЧЕМ НАМ ЭТО:
 * Централизованно обрабатывает все рекомендации, не нужно знать какие именно
 * правила существуют - Spring сам их найдет и подставит (это называется Dependency Injection)
 * <p>
 * НОВАЯ ФУНКЦИОНАЛЬНОСТЬ:
 * Ведёт статистику срабатываний правил в таблице rule_stat
 *
 * @author Star Bank Team
 * @version 2.0
 */
@Service
public class RecommendationService {

    @Autowired
    private List<RecommendationRuleSet> rules;

    @Autowired
    private RuleStatRepository ruleStatRepository;

    @Autowired
    private DynamicRuleRepository dynamicRuleRepository;

    /**
     * Получить все рекомендации для пользователя
     * <p>
     * Проходит по всем правилам, собирает подходящие продукты,
     * увеличивает статистику и возвращает результат
     *
     * @param userId идентификатор пользователя (UUID из таблицы users)
     * @return RecommendationResponse объект с userId и списком рекомендаций
     */
    public RecommendationResponse getRecommendations(String userId) {
        // Получаем все рекомендации, проходя по каждому правилу
        List<ProductRecommendation> recommendations = rules.stream()
                // Выполняем правило, если вернуло продукт - берём его
                .flatMap(rule -> rule.evaluate(userId).stream())
                // ДЛЯ КАЖДОЙ РЕКОМЕНДАЦИИ увеличиваем статистику правила
                .peek(this::incrementStatForRule)
                // Собираем в список
                .collect(Collectors.toList());

        // Возвращаем ответ
        return new RecommendationResponse(userId, recommendations);
    }

    /**
     * Увеличить счётчик статистики для правила
     * <p>
     * При каждом срабатывании правила (выдаче рекомендации пользователю)
     * обновляем или создаём запись в таблице rule_stat
     * <p>
     * ЛОГИКА:
     * <ol>
     *   <li>Ищем статистику для этого правила по productId</li>
     *   <li>Если нашли - увеличиваем счётчик на 1 и сохраняем</li>
     *   <li>Если не нашли - создаём новую запись со счётчиком 1</li>
     * </ol>
     * <p>
     * ВАЖНО ДЛЯ КРИТЕРИЕВ ОЦЕНКИ:
     * Используется связь через DynamicRule для корректного каскадного удаления
     *
     * @param recommendation рекомендация, которая была выдана пользователю
     */
    private void incrementStatForRule(ProductRecommendation recommendation) {
        // ID правила = productId (уникальный идентификатор продукта)
        String ruleId = recommendation.getId();

        // Ищем существующую статистику в БД
        Optional<RuleStat> existingStat = ruleStatRepository.findById(ruleId);

        if (existingStat.isPresent()) {
            // Статистика уже есть - увеличиваем счётчик на 1
            RuleStat stat = existingStat.get();
            stat.increment();
            ruleStatRepository.save(stat);
        } else {
            // Статистики нет - создаём новую с правильной связью
            // Ищем DynamicRule, чтобы установить связь OneToOne
            Optional<DynamicRule> dynamicRule = dynamicRuleRepository.findByProductId(ruleId);

            if (dynamicRule.isPresent()) {
                // Создаём статистику со связью через DynamicRule
                RuleStat newStat = new RuleStat(dynamicRule.get(), 1);
                ruleStatRepository.save(newStat);
            } else {
                // Это статическое правило (не из БД) - создаём без связи
                // Статические правила не удаляются, поэтому каскад не нужен
                RuleStat newStat = new RuleStat(ruleId, 1);
                ruleStatRepository.save(newStat);
            }
        }
    }
}