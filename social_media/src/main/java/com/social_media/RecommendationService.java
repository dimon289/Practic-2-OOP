package com.social_media;

// Клас для надання рекомендацій контенту користувачам
// Залежність від публікацій
public class RecommendationService {
    // Список доступних рекомендацій
    private java.util.List<String> recommendations;

    // Конструктор для ініціалізації служби рекомендацій
    public RecommendationService() {
        this.recommendations = new java.util.ArrayList<>();
        // Додання прикладів рекомендацій
        recommendations.add("Цікава стаття про технологію");
        recommendations.add("Популярна гра для мобільних пристроїв");
        recommendations.add("Навчальний курс з програмування");
        recommendations.add("Мотивуючий контент від впливових осіб");
        recommendations.add("Новини з вашої сфери інтересів");
    }

    // Метод для отримання рекомендацій користувачу (залежність)
    public String[] getRecommendations(int userId) {
        System.out.println("[Рекомендації] Генерування рекомендацій для користувача ID: " + userId);
        
        // Імітація вибору рекомендацій на основі ідентифікатора користувача
        int count = (userId % 3) + 2; // 2-4 рекомендацій на користувача
        String[] result = new String[Math.min(count, recommendations.size())];
        
        for (int i = 0; i < result.length; i++) {
            result[i] = recommendations.get((userId + i) % recommendations.size());
        }
        
        return result;
    }

    // Метод для виведення рекомендацій
    public void displayRecommendations(int userId) {
        String[] recs = getRecommendations(userId);
        System.out.println("[Рекомендації] Список рекомендацій для користувача " + userId + ":");
        for (int i = 0; i < recs.length; i++) {
            System.out.println("[Рекомендації]   " + (i + 1) + ". " + recs[i]);
        }
    }
}
