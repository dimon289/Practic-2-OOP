package com.social_media;

import com.google.inject.Guice;
import com.google.inject.Injector;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  Демонстрація соціальної мережі - Java OOP");
        System.out.println("========================================\n");

        Injector injector = Guice.createInjector(new SocialnetworkModule());

        // ✅ Post створюється ТІЛЬКИ Guice
        Post post = injector.getInstance(Post.class);

        // ✅ ініціалізація даних через setters
        post.setId(1001);
        post.setText("Шикарний день на пляжі! 🌊");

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
