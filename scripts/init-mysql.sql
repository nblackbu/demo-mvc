-- MySQL на порту 3310 (как demo-data / demo-tx)
-- Workbench: подключись к localhost:3310 и выполни скрипт
-- CLI: mysql -h 127.0.0.1 -P 3310 -u root -proot < scripts/init-mysql.sql

CREATE DATABASE IF NOT EXISTS shop_mvc
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE shop_mvc;

DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(200)  NOT NULL,
    category    VARCHAR(100)  NOT NULL,
    price       DECIMAL(12, 2) NOT NULL,
    description VARCHAR(1000) NULL
);

INSERT INTO products (name, category, price, description) VALUES
('iPhone 15', 'phones', 89990.00, 'Смартфон Apple'),
('Samsung Galaxy S24', 'phones', 79990.00, 'Смартфон Samsung'),
('MacBook Air M3', 'laptops', 129990.00, 'Ноутбук Apple'),
('Clean Code', 'books', 1990.00, 'Книга Роберта Мартина'),
('Effective Java', 'books', 2490.00, 'Книга Джошуа Блоха');
