//package com.backend.util.database_connection;
//
//import java.io.IOException;
//import java.io.InputStream;
//import java.util.Properties;
//
//public class ConnectionFactoryProvider {
//    private static ConnectionFactory connectionFactory;
//
//    public static ConnectionFactory getConnectionFactory() {
//        if (connectionFactory == null) {
//             connectionFactory = createConnectionFactory();
//        }
//        return connectionFactory;
//    }
//
//    private static ConnectionFactory createConnectionFactory() {
//        try (InputStream input = ConnectionFactoryProvider.class
//                .getClassLoader()
//                .getResourceAsStream("application.properties")) {
//
//            Properties props = new Properties();
//            props.load(input);
//
//            return new HikariConnectionFactory(
//                    props.getProperty("db.url"),
//                    props.getProperty("db.username"),
//                    props.getProperty("db.password")
//            );
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to initialize ConnectionFactory", e);
//        }
//    }
//}
