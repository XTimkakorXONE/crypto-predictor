CREATE SCHEMA IF NOT EXISTS user_management;
CREATE SCHEMA IF NOT EXISTS trading;
CREATE SCHEMA IF NOT EXISTS analytics;


CREATE TABLE user_management.users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       balance DECIMAL(12, 2) DEFAULT 0 NOT NULL,
                       rating Integer DEFAULT 0 NOT NULL,
                       role VARCHAR(20) DEFAULT 'USER' NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE trading.crypto (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        symbol VARCHAR(20) UNIQUE NOT NULL,
                        current_price DECIMAL(18, 8),
                        image_url VARCHAR(255),
                        added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE trading.crypto_price_cache (
                                    id SERIAL PRIMARY KEY,
                                    crypto_id BIGINT REFERENCES trading.crypto(id),
                                    price NUMERIC(18, 8) NOT NULL,
                                    timestamp TIMESTAMP NOT NULL
);
ALTER TABLE trading.crypto_price_cache
ADD CONSTRAINT unique_crypto UNIQUE (crypto_id);

CREATE TABLE trading.bets (
                      id BIGSERIAL PRIMARY KEY,
                      user_id BIGINT REFERENCES user_management.users(id),
                      crypto_id BIGINT REFERENCES trading.crypto(id),
                      direction BOOLEAN NOT NULL,
                      start_price DECIMAL(18, 8) NOT NULL,
                      end_price DECIMAL(18, 8),
                      amount DECIMAL(12, 2) NOT NULL,
                      coefficient DECIMAL(5, 2) DEFAULT 1.5,
                      status VARCHAR(20) DEFAULT 'ACCEPTED',
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                      resolved_at TIMESTAMP
);

CREATE TABLE user_management.favorites (
                           user_id BIGINT REFERENCES user_management.users(id),
                           crypto_id BIGINT REFERENCES trading.crypto(id),
                           added_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           PRIMARY KEY (user_id, crypto_id)
);

CREATE TABLE analytics.price_points (
                              id BIGSERIAL PRIMARY KEY,
                              crypto_id BIGINT REFERENCES trading.crypto(id),
                              price DECIMAL(18, 8) NOT NULL,
                              timestamp TIMESTAMP NOT NULL
);

CREATE TABLE trading.alerts (
                        id BIGSERIAL PRIMARY KEY,
                        user_id BIGINT REFERENCES user_management.users(id),
                        crypto_id BIGINT REFERENCES trading.crypto(id),
                        threshold_price DECIMAL(18, 8) NOT NULL,
                        condition VARCHAR(5) NOT NULL,
                        active BOOLEAN DEFAULT TRUE,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_management.notifications (
                               id BIGSERIAL PRIMARY KEY,
                               user_id BIGINT REFERENCES user_management.users(id),
                               message TEXT NOT NULL,
                               read BOOLEAN DEFAULT FALSE,
                               created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_management.transactions (
                              id BIGSERIAL PRIMARY KEY,
                              user_id BIGINT REFERENCES user_management.users(id),
                              type VARCHAR(20) NOT NULL,
                              amount DECIMAL(12, 2) NOT NULL,
                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_username ON user_management.users(username);
CREATE INDEX idx_users_email ON user_management.users(email);
CREATE INDEX idx_users_rating ON user_management.users(rating DESC);

CREATE INDEX idx_crypto_symbol ON trading.crypto(symbol);
CREATE INDEX idx_crypto_current_price ON trading.crypto(current_price);

CREATE INDEX idx_bets_user_id ON trading.bets(user_id);
CREATE INDEX idx_bets_crypto_id ON trading.bets(crypto_id);
CREATE INDEX idx_bets_status ON trading.bets(status);
CREATE INDEX idx_bets_created_at ON trading.bets(created_at);

CREATE INDEX idx_favorites_user_id ON user_management.favorites(user_id);
CREATE INDEX idx_favorites_crypto_id ON user_management.favorites(crypto_id);

CREATE INDEX idx_price_points_crypto_time ON analytics.price_points(crypto_id, timestamp);
CREATE INDEX idx_price_points_timestamp ON analytics.price_points(timestamp);

CREATE INDEX idx_alerts_user_id ON trading.alerts(user_id);
CREATE INDEX idx_alerts_active ON trading.alerts(active);

CREATE INDEX idx_notifications_user_id ON user_management.notifications(user_id);
CREATE INDEX idx_notifications_read ON user_management.notifications(read);

CREATE INDEX idx_transactions_user_id ON user_management.transactions(user_id);
CREATE INDEX idx_transactions_created_at ON user_management.transactions(created_at);

