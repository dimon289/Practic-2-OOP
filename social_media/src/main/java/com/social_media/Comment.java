package com.social_media;

// Клас для представлення коментаря до публікації
// Входить до композиції з класом Post
public class Comment {
    // Унікальний ідентифікатор коментаря
    private int id;
    // Ім'я автора коментаря
    private String author;
    // Текст коментаря
    private String text;

    // Конструктор для ініціалізації коментаря
    public Comment(int id, String author, String text) {
        this.id = id;
        this.author = author;
        this.text = text;
    }

    // Геттер для отримання ідентифікатора
    public int getId() {
        return id;
    }

    // Геттер для отримання імені автора
    public String getAuthor() {
        return author;
    }

    // Геттер для отримання тексту
    public String getText() {
        return text;
    }

    // Метод для редагування коментаря
    public void edit(String newText) {
        System.out.println("[Редагування] Коментар ID " + id + " від " + author + " змінено на: \"" + newText + "\"");
        this.text = newText;
    }

    // Метод для виведення інформації про коментар
    public void display() {
        System.out.println("[Коментар] ID: " + id + " | Автор: " + author + " | Текст: \"" + text + "\"");
    }
}
