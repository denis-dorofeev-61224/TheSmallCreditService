-- Создание таблиц
CREATE TABLE IF NOT EXISTS users (
    id VARCHAR(36) PRIMARY KEY
);

CREATE TABLE IF NOT EXISTS product (
    id VARCHAR(36) PRIMARY KEY,
    type VARCHAR(50),
    name VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS transaction (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36),
    product_id VARCHAR(36),
    type VARCHAR(20),
    amount DECIMAL(20,2)
);

-- Очистка данных
DELETE FROM transaction;
DELETE FROM product;
DELETE FROM users;

-- Тестовые пользователи из ТЗ
INSERT INTO users (id) VALUES
('cd515076-5d8a-44be-930e-8d4fcb79f42d'),
('d4a4d619-9a0c-4fc5-b0cb-76c49409546b'),
('1f9b149c-6577-448a-bc94-16bea229b71a');

-- Продукты
INSERT INTO product (id, type, name) VALUES
('p1', 'DEBIT', 'Debit Card'),
('p2', 'SAVING', 'Saving Account'),
('p3', 'INVEST', 'Investment Account'),
('p4', 'CREDIT', 'Credit Card');

-- Транзакции для пользователя 1 (Invest 500 - подходит: есть DEBIT, нет INVEST, SAVING пополнения >1000)
INSERT INTO transaction (id, user_id, product_id, type, amount) VALUES
('t1', 'cd515076-5d8a-44be-930e-8d4fcb79f42d', 'p1', 'DEPOSIT', 1000),
('t2', 'cd515076-5d8a-44be-930e-8d4fcb79f42d', 'p2', 'DEPOSIT', 2000);

-- Транзакции для пользователя 2 (Top Saving - подходит: есть DEBIT, пополнения >=50000, пополнения > траты)
INSERT INTO transaction (id, user_id, product_id, type, amount) VALUES
('t3', 'd4a4d619-9a0c-4fc5-b0cb-76c49409546b', 'p1', 'DEPOSIT', 60000),
('t4', 'd4a4d619-9a0c-4fc5-b0cb-76c49409546b', 'p1', 'WITHDRAW', 10000);

-- Транзакции для пользователя 3 (Simple Credit - подходит: нет CREDIT, пополнения > траты, траты >100000)
INSERT INTO transaction (id, user_id, product_id, type, amount) VALUES
('t5', '1f9b149c-6577-448a-bc94-16bea229b71a', 'p1', 'DEPOSIT', 200000),
('t6', '1f9b149c-6577-448a-bc94-16bea229b71a', 'p1', 'WITHDRAW', 150000);