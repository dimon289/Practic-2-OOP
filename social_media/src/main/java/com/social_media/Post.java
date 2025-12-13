package com.social_media;

import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;

// Клас для представлення публікації
// Має зв'язок агрегації з класом Comment
public class Post {

    private int id;
    private String text;

    // Агрегація
    private List<Comment> comments = new ArrayList<>();

    // Залежність
    private PostService postService;

    // ✅ ВПРОВАДЖЕННЯ ЗАЛЕЖНОСТІ ЧЕРЕЗ КОНСТРУКТОР
    @Inject
    public Post(PostService postService) {
        this.postService = postService;
    }

    // Конструктор для ініціалізації даних
    public Post(int id, String text, PostService postService) {
        this.id = id;
        this.text = text;
        this.postService = postService;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
        postService.saveComment(comment);
        System.out.println("[Коментар] Збережено в БД: " + comment.getText());
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void display() {
        System.out.println("[Публікація] " + text + " | Коментарів: " + comments.size());
    }
}
