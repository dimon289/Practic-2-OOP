package com.social_media;

import com.google.inject.Guice;
import com.google.inject.Injector;

// Головний клас програми
public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  Демонстрація соціальної мережі - Java OOP");
        System.out.println("========================================\n");

        // Ініціалізація Google Guice
        Injector injector = Guice.createInjector(new SocialnetworkModule());

        // ✅ Post створюється через Guice (constructor DI)
        Post post = injector.getInstance(Post.class);

        // Ініціалізація даних публікації
        post = new Post(
                1001,
                "Шикарний день на пляжі! 🌊",
                injector.getInstance(PostService.class)
        );

        // Додавання коментарів (збереження в БД)
        post.addComment(new Comment(1, "Alice", "Виглядає чудово!"));
        post.addComment(new Comment(2, "Bob", "Хочу туди ж!"));
        post.addComment(new Comment(3, "Charlie", "Дотримуйтесь правил спільноти!"));

        System.out.println("\n[Коментарі до публікації]:");
        for (Comment c : post.getComments()) {
            c.display();
        }

        System.out.println("\n========================================");
        System.out.println("  Дані коментарів збережено в БД SQLite");
        System.out.println("========================================");
    }
}
