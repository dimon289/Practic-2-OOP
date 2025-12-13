package com.social_media;

import com.google.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PostService {

    private final Connection connection;

    @Inject
    public PostService(Connection connection) {
        this.connection = connection;
    }

    public void saveComment(Comment comment) {
        String sql = "INSERT INTO comments (id, author, text) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, comment.getId());
            ps.setString(2, comment.getAuthor());
            ps.setString(3, comment.getText());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save comment", e);
        }
    }
}
