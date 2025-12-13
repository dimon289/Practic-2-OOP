package com.social_media;

import com.google.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

// Сервіс для збереження коментарів у БД
public class PostService {

    private Connection connection;

    @Inject
    public PostService(Connection connection) {
        this.connection = connection;
    }

    public void saveComment(Comment comment) {
        String sql = "INSERT INTO comments (id, author, text) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, comment.getId());
            stmt.setString(2, comment.getAuthor());
            stmt.setString(3, comment.getText());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Помилка збереження коментаря", e);
        }
    }
}
