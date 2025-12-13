package com.social_media;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.name.Names;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SocialnetworkModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(String.class)
                .annotatedWith(Names.named("JDBC_URL"))
                .toInstance("jdbc:sqlite:target/socialnetwork.db");
    }

    @Provides
    @Singleton
    Connection provideConnection(@Named("JDBC_URL") String url) {
        try {
            Connection connection = DriverManager.getConnection(url);
            createCommentsTable(connection);
            return connection;
        } catch (SQLException e) {
            throw new RuntimeException("DB connection failed", e);
        }
    }

    private void createCommentsTable(Connection connection) {
    String sql =
            "CREATE TABLE IF NOT EXISTS comments (" +
            "id INTEGER, " +
            "author TEXT, " +
            "text TEXT" +
            ")";


        try (Statement st = connection.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Table creation failed", e);
        }
    }
}
