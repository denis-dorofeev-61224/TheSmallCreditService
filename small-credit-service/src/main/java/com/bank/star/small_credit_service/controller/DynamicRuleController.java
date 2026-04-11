package com.bank.star.small_credit_service.controller;

import com.bank.star.small_credit_service.dto.RuleRequest;
import com.bank.star.small_credit_service.dto.RuleResponse;
import com.bank.star.small_credit_service.entity.DynamicRule;
import com.bank.star.small_credit_service.repository.DynamicRuleRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/rule")
public class DynamicRuleController {

    @Autowired
    private DynamicRuleRepository repository;

    @Autowired
    private ObjectMapper objectMapper;

    // POST /rule - создать новое динамическое правило
    @PostMapping
    public RuleResponse createRule(@RequestBody RuleRequest request) {
        try {
            // Превращаем список правил (rule) в JSON-строку для сохранения в БД
            String ruleJson = objectMapper.writeValueAsString(request.getRule());

            // Создаём сущность для БД
            DynamicRule entity = new DynamicRule(
                    request.getProductName(),
                    request.getProductId(),
                    request.getProductText(),
                    ruleJson
            );

            // Сохраняем в БД
            DynamicRule saved = repository.save(entity);

            // Формируем ответ
            RuleResponse response = new RuleResponse();
            response.setId(saved.getId());
            response.setProductName(saved.getProductName());
            response.setProductId(saved.getProductId());
            response.setProductText(saved.getProductText());
            response.setRule(request.getRule()); // возвращаем тот же JSON, что пришёл

            return response;

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ошибка сохранения правила", e);
        }
    }

    // GET /rule - получить все правила
    @GetMapping
    public Map<String, List<RuleResponse>> listRules() {
        List<DynamicRule> rules = repository.findAll();

        List<RuleResponse> data = rules.stream().map(rule -> {
            try {
                // Превращаем JSON-строку из БД обратно в список объектов
                List<Map<String, Object>> ruleJson = objectMapper.readValue(
                        rule.getRuleJson(),
                        List.class
                );

                RuleResponse resp = new RuleResponse();
                resp.setId(rule.getId());
                resp.setProductName(rule.getProductName());
                resp.setProductId(rule.getProductId());
                resp.setProductText(rule.getProductText());
                resp.setRule(ruleJson);

                return resp;
            } catch (Exception e) {
                return null; // если ошибка парсинга — пропускаем это правило
            }
        }).filter(resp -> resp != null).collect(Collectors.toList());

        return Map.of("data", data);
    }

    // DELETE /rule/{productId} - удалить правило по productId
    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRule(@PathVariable String productId) {
        repository.deleteByProductId(productId);
    }
}