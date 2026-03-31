package com.bank.star.small_credit_service.dto;

import java.util.List;


public class RecommendationResponse {
    private String userId;
    private List<ProductRecommendation> recommendations;

    public RecommendationResponse() {}

    public RecommendationResponse(String userId, List<ProductRecommendation> recommendations) {
        this.userId = userId;
        this.recommendations = recommendations;
    }

    // Геттеры (руками!)
    public String getUserId() {
        return userId;
    }

    public List<ProductRecommendation> getRecommendations() {
        return recommendations;
    }

    // Сеттеры (тоже нужны)
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setRecommendations(List<ProductRecommendation> recommendations) {
        this.recommendations = recommendations;
    }
}