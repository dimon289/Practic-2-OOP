package com.social_media;

import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;

public class Post {

    private int id;
    private String text;

    private List<Comment> comments = new ArrayList<>();
    private PostService postService;

    // ✅ no-arg constructor для Guice
    public Post() {}

    // ❌ constructor-DI закоментовано (практична 3)
    // @Inject
    // public Post(PostService postService) {
    //     this.postService = postService;
    // }

    // ✅ setter-DI
    @Inject
    public void setPostService(PostService postService) {
        this.postService = postService;
    }

    // ✅ setters для даних (ВАЖЛИВО)
    public void setId(int id) {
        this.id = id;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
        postService.saveComment(comment);
        System.out.println("[Коментар] Збережено в БД: " + comment.getText());
    }

    public List<Comment> getComments() {
        return comments;
    }
}
