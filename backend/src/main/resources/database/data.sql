-- Вставляем пользователей
INSERT INTO user_management.users (username, email, password_hash, balance, rating, role) VALUES
                                                                                              ('crypto_trader', 'trader@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 15000.00, 3500.75, 'USER'),
                                                                                              ('bitcoin_lover', 'btc_lover@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 8000.50, 2200.25, 'USER'),
                                                                                              ('eth_enthusiast', 'eth_fan@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 12000.75, 4100.50, 'USER'),
                                                                                              ('crypto_newbie', 'newbie@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 5000.00, 800.00, 'USER'),
                                                                                              ('admin', 'admin@cryptpredictor.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 50000.00, 7500.00, 'ADMIN'),
                                                                                              ('pro_trader', 'pro@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 30000.25, 6800.75, 'USER'),
                                                                                              ('crypto_queen', 'queen@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 18000.50, 5200.25, 'USER'),
                                                                                              ('hodl_master', 'hodl@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMye', 9500.75, 3100.50, 'USER');

-- Вставляем криптовалюты
INSERT INTO trading.crypto (name, symbol, current_price, image_url) VALUES
                                                                        ('Bitcoin', 'BTC', 45230.75, '/images/btc.png'),
                                                                        ('Ethereum', 'ETH', 3245.60, '/images/eth.png'),
                                                                        ('Cardano', 'ADA', 1.28, '/images/ada.png'),
                                                                        ('Solana', 'SOL', 118.90, '/images/sol.png'),
                                                                        ('Binance Coin', 'BNB', 345.25, '/images/bnb.png'),
                                                                        ('Ripple', 'XRP', 0.68, '/images/xrp.png'),
                                                                        ('Polkadot', 'DOT', 8.45, '/images/dot.png'),
                                                                        ('Dogecoin', 'DOGE', 0.12, '/images/doge.png'),
                                                                        ('Polygon', 'MATIC', 1.05, '/images/matic.png'),
                                                                        ('Litecoin', 'LTC', 78.30, '/images/ltc.png');

-- Вставляем ставки (примеры реальных ставок)
INSERT INTO trading.bets (user_id, crypto_id, direction, start_price, amount, coefficient, status, created_at) VALUES
                                                                                                                   (1, 1, true, 45000.00, 500.00, 1.8, 'WON', NOW() - INTERVAL '2 hours'),
                                                                                                                   (1, 2, false, 3300.00, 300.00, 2.1, 'LOST', NOW() - INTERVAL '3 hours'),
                                                                                                                   (2, 1, true, 44800.00, 1000.00, 1.5, 'ACCEPTED', NOW() - INTERVAL '5 minutes'),
                                                                                                                   (3, 3, true, 1.25, 200.00, 3.2, 'WON', NOW() - INTERVAL '1 hour'),
                                                                                                                   (4, 4, false, 120.00, 150.00, 2.5, 'ACCEPTED', NOW() - INTERVAL '8 minutes'),
                                                                                                                   (5, 2, true, 3220.00, 2000.00, 1.7, 'WON', NOW() - INTERVAL '30 minutes'),
                                                                                                                   (6, 5, false, 350.00, 800.00, 2.8, 'LOST', NOW() - INTERVAL '2 hours'),
                                                                                                                   (7, 1, true, 45100.00, 1200.00, 1.6, 'ACCEPTED', NOW() - INTERVAL '3 minutes');

UPDATE trading.bets SET
                        end_price = 45500.00,
                        resolved_at = NOW() - INTERVAL '1 hour'
WHERE id = 1 AND status = 'WON';

UPDATE trading.bets SET
                        end_price = 3350.00,
                        resolved_at = NOW() - INTERVAL '2 hours'
WHERE id = 2 AND status = 'LOST';

UPDATE trading.bets SET
                        end_price = 1.30,
                        resolved_at = NOW() - INTERVAL '45 minutes'
WHERE id = 4 AND status = 'WON';

UPDATE trading.bets SET
                        end_price = 355.00,
                        resolved_at = NOW() - INTERVAL '1.5 hours'
WHERE id = 7 AND status = 'LOST';

INSERT INTO user_management.favorites (user_id, crypto_id) VALUES
                                                       (1, 1), (1, 2), (1, 3),
                                                       (2, 1), (2, 4),
                                                       (3, 2), (3, 5),
                                                       (4, 1), (4, 3), (4, 6),
                                                       (5, 1), (5, 2), (5, 3), (5, 4), (5, 5);

-- Создаем алерты
INSERT INTO trading.alerts (user_id, crypto_id, threshold_price, condition, active) VALUES
                                                                                        (1, 1, 46000.00, '>', true),
                                                                                        (1, 2, 3000.00, '<', true),
                                                                                        (2, 1, 44000.00, '<', true),
                                                                                        (3, 3, 1.50, '>', true),
                                                                                        (4, 4, 100.00, '<', false),
                                                                                        (5, 1, 50000.00, '>', true);

INSERT INTO analytics.price_points (crypto_id, price, timestamp) VALUES
                                                                     (1, 45000.00, NOW() - INTERVAL '60 minutes'),
                                                                     (1, 45100.00, NOW() - INTERVAL '55 minutes'),
                                                                     (1, 44900.00, NOW() - INTERVAL '50 minutes'),
                                                                     (1, 45200.00, NOW() - INTERVAL '45 minutes'),
                                                                     (1, 45300.00, NOW() - INTERVAL '40 minutes'),
                                                                     (1, 45150.00, NOW() - INTERVAL '35 minutes'),
                                                                     (1, 45250.00, NOW() - INTERVAL '30 minutes'),
                                                                     (1, 45400.00, NOW() - INTERVAL '25 minutes'),
                                                                     (1, 45500.00, NOW() - INTERVAL '20 minutes'),
                                                                     (1, 45300.00, NOW() - INTERVAL '15 minutes'),
                                                                     (1, 45230.75, NOW() - INTERVAL '5 minutes');

INSERT INTO user_management.transactions (user_id, type, amount) VALUES
                                                                     (1, 'DEPOSIT', 1000.00),
                                                                     (1, 'BET', -500.00),
                                                                     (1, 'WIN', 900.00),
                                                                     (2, 'DEPOSIT', 2000.00),
                                                                     (2, 'BET', -1000.00),
                                                                     (3, 'DEPOSIT', 1500.00),
                                                                     (3, 'BET', -200.00),
                                                                     (3, 'WIN', 640.00),
                                                                     (4, 'DEPOSIT', 800.00),
                                                                     (4, 'BET', -150.00);

INSERT INTO user_management.notifications (user_id, message, read) VALUES
                                                                     (1, 'Ваша ставка на Bitcoin выиграла! +900.00', false),
                                                                     (1, 'Bitcoin достиг цены 45500.00', true),
                                                                     (2, 'Создана новая ставка на Bitcoin', false),
                                                                     (3, 'Ваша ставка на Cardano выиграла! +640.00', false),
                                                                     (4, 'Solana приближается к вашей целевой цене', true),
                                                                     (5, 'Новый пользователь зарегистрировался', true);