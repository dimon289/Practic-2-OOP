package com.social_media;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.inject.name.Names;

import java.sql.Connection;
import java.sql.DriverManager;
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
            createTable(connection);
            return connection;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void createTable(Connection connection) {
String sql =
                "CREATE TABLE IF NOT EXISTS comments (" +
                "id INTEGER, " +
                "author TEXT, " +
                "text TEXT" +
                ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
