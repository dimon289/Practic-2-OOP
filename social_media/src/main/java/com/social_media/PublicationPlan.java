package com.social_media;

// Інтерфейс для планування публікацій
// Визначає договір для всіх класів, які можуть планувати публікації
public interface PublicationPlan {
    // Метод для планування публікації з певним текстом
    void planPublication(String text);
}
