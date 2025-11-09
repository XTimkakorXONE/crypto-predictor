package com.backend.util.database_connection;

import com.backend.util.di.Component;
import com.backend.util.di.Inject;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

@Component
public class HikariConnectionFactory implements ConnectionFactory {
    private static final Logger logger = LoggerFactory.getLogger(HikariConnectionFactory.class);
    private final HikariDataSource dataSource;

    @Inject
    public HikariConnectionFactory() {
        try (InputStream input = HikariConnectionFactory.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new RuntimeException("Cannot find application.properties");
            }

            Properties props = new Properties();
            props.load(input);


            HikariConfig config = new HikariConfig();
            config.setDriverClassName("org.postgresql.Driver");
            config.setJdbcUrl(props.getProperty("db.url"));
            config.setUsername(props.getProperty("db.username"));
            config.setPassword(props.getProperty("db.password"));
            config.addDataSourceProperty("cachePrepStmts", "true");
            config.addDataSourceProperty("prepStmtCacheSize", "250");
            config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
            config.setMaximumPoolSize(10);
            config.setMinimumIdle(2);
            config.setConnectionTimeout(30000);
            config.setMaxLifetime(1800000);

            this.dataSource = new HikariDataSource(config);
            logger.info("HikariCP initialized");

        } catch (IOException e) {
            throw new RuntimeException("Failed to load database properties", e);
        }
    }

    @Override
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void close() {
        if (dataSource != null) {
            dataSource.close();
            logger.info("HikariCP closed");
        }
    }
}