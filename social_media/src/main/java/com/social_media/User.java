package com.social_media;

// Клас Користувач, що спадкує NetworkParticipant та реалізує PublicationPlan
public class User extends NetworkParticipant implements PublicationPlan {
    // Баланс або репутація користувача
    private int balance;

    // Конструктор для ініціалізації користувача
    public User(int id, String name, int balance) {
        super(id, name);
        this.balance = balance;
    }

    // Геттер для отримання балансу
    public int getBalance() {
        return balance;
    }

    // Сеттер для встановлення балансу
    public void setBalance(int balance) {
        this.balance = balance;
    }

    // Реалізація методу входу через єдиний акаунт
    @Override
    public void loginWithSSO() {
        System.out.println("[SSO] Користувач " + getName() + " війшов через єдиний акаунт");
    }

    // Реалізація методу налаштування приватності
    @Override
    public void configurePrivacy() {
        System.out.println("[Приватність] Користувач " + getName() + " налаштував параметри приватності");
    }

    // Реалізація методу для планування публікації
    @Override
    public void planPublication(String text) {
        System.out.println("[Планування] Користувач " + getName() + " запланував публікацію: \"" + text + "\"");
    }

    // Метод для оскарження видалення допису
    public void appealDeletion(int postId) {
        System.out.println("[Оскарження] Користувач " + getName() + " оскаржує видалення допису ID: " + postId);
    }

    // Final-метод для показу профілю користувача (не може бути перевизначений)
    public final void showProfile() {
        System.out.println("[Профіль] ===== Профіль користувача " + getName() + " =====");
        System.out.println("[Профіль] ID: " + getId());
        System.out.println("[Профіль] Ім'я: " + getName());
        System.out.println("[Профіль] Баланс: " + balance);
        System.out.println("[Профіль] =====================================");
    }
}
