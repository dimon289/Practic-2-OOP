package com.social_media;

// Клас Модератор, що спадкує NetworkParticipant та реалізує PublicationPlan
public class Moderator extends NetworkParticipant implements PublicationPlan {
    // Рівень доступу модератора (0 - базовий, 1 - середній, 2 - адміністратор)
    private int accessLevel;

    // Конструктор для ініціалізації модератора
    public Moderator(int id, String name, int accessLevel) {
        super(id, name);
        this.accessLevel = accessLevel;
    }

    // Геттер для отримання рівня доступу
    public int getAccessLevel() {
        return accessLevel;
    }

    // Реалізація методу входу через єдиний акаунт
    @Override
    public void loginWithSSO() {
        System.out.println("[SSO] Модератор " + getName() + " війшов через єдиний акаунт");
    }

    // Реалізація методу налаштування приватності
    @Override
    public void configurePrivacy() {
        System.out.println("[Приватність] Модератор " + getName() + " налаштував параметри приватності");
    }

    // Реалізація методу для планування публікації
    @Override
    public void planPublication(String text) {
        System.out.println("[Планування] Модератор " + getName() + " запланував оголошення: \"" + text + "\"");
    }

    // Метод для перегляду матеріалу
    public void reviewContent(int postId) {
        System.out.println("[Перегляд] Модератор " + getName() + " переглядає допис ID: " + postId);
    }

    // Метод для надання пояснення щодо видалення
    public void provideExplanation(int postId) {
        System.out.println("[Пояснення] Модератор " + getName() + " надав пояснення щодо видалення допису ID: " + postId);
    }
}
