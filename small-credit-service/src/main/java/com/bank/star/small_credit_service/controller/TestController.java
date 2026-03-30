package com.bank.star.small_credit_service.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
// это тестовый контроллер для того чтобы проверить как мы присоеденились к БД
@RestController
public class TestController {

    @GetMapping("/test")
    public Map<String, String> test() {
        return Map.of("status", "OK", "message", "Сервис работает, ветка develop создана!");
    }
}

