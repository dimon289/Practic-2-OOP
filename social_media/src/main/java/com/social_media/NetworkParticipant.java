package com.social_media;

// Абстрактний клас, що представляє учасника соціальної мережі
// Базовий клас для Користувача, Модератора та Батьківського контролю
public abstract class NetworkParticipant {
    // Унікальний ідентифікатор учасника
    private int id;
    // Ім'я учасника
    private String name;

    // Конструктор для ініціалізації учасника з ідентифікатором та ім'ям
    public NetworkParticipant(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Геттер для отримання ідентифікатора
    public int getId() {
        return id;
    }

    // Геттер для отримання імені
    public String getName() {
        return name;
    }

    // Абстрактний метод для входу через єдиний акаунт (SSO)
    public abstract void loginWithSSO();

    // Абстрактний метод для налаштування приватності
    public abstract void configurePrivacy();
}
