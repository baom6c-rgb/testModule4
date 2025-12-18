DROP DATABASE IF EXISTS order_management;
CREATE DATABASE order_management;
USE order_management;

CREATE TABLE category (
    ma_loai_sp BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_loai_sp VARCHAR(100) NOT NULL
);

INSERT INTO category (ten_loai_sp) VALUES
('Điện thoại'),
('Laptop'),
('Phụ kiện');

CREATE TABLE product (
    ma_sp BIGINT AUTO_INCREMENT PRIMARY KEY,
    ten_sp VARCHAR(150) NOT NULL,
    gia_sp DECIMAL(15,2) NOT NULL,
    tinh_trang_sp VARCHAR(50),
    ma_loai_sp BIGINT NOT NULL,
    CONSTRAINT fk_product_category
        FOREIGN KEY (ma_loai_sp)
        REFERENCES category(ma_loai_sp)
);

INSERT INTO product (ten_sp, gia_sp, tinh_trang_sp, ma_loai_sp) VALUES
-- Điện thoại
('iPhone 15', 25000000, 'Còn hàng', 1),
('iPhone 14', 21000000, 'Còn hàng', 1),
('Samsung S24', 22000000, 'Còn hàng', 1),
('Samsung S23', 19500000, 'Còn hàng', 1),
('Xiaomi 13', 14500000, 'Còn hàng', 1),

-- Laptop
('MacBook Pro M3', 45000000, 'Còn hàng', 2),
('MacBook Air M2', 32000000, 'Còn hàng', 2),
('Dell XPS 13', 29000000, 'Còn hàng', 2),
('HP Spectre', 27000000, 'Còn hàng', 2),
('Asus ZenBook', 26000000, 'Còn hàng', 2),

-- Phụ kiện
('Chuột Logitech', 500000, 'Còn hàng', 3),
('Bàn phím cơ Keychron', 2500000, 'Còn hàng', 3),
('Tai nghe Sony', 3500000, 'Còn hàng', 3),
('Webcam Logitech', 2200000, 'Còn hàng', 3),
('Sạc nhanh Anker', 1200000, 'Còn hàng', 3);

CREATE TABLE orders (
    ma_don_hang BIGINT AUTO_INCREMENT PRIMARY KEY,
    ngay_mua DATETIME NOT NULL,
    so_luong INT NOT NULL,
    ma_sp BIGINT NOT NULL,
    CONSTRAINT fk_orders_product
        FOREIGN KEY (ma_sp)
        REFERENCES product(ma_sp)
);

INSERT INTO orders (ngay_mua, so_luong, ma_sp) VALUES
('2024-12-01 09:00:00', 1, 1),
('2024-12-02 10:30:00', 2, 2),
('2024-12-03 11:45:00', 3, 3),
('2024-12-04 14:00:00', 1, 4),
('2024-12-05 15:30:00', 2, 5),

('2024-12-06 09:15:00', 1, 6),
('2024-12-07 10:45:00', 2, 7),
('2024-12-08 13:00:00', 3, 8),
('2024-12-09 16:20:00', 1, 9),
('2024-12-10 17:45:00', 2, 10),

('2024-12-11 09:10:00', 4, 11),
('2024-12-12 10:40:00', 2, 12),
('2024-12-13 13:25:00', 3, 13),
('2024-12-14 15:50:00', 1, 14),
('2024-12-15 18:10:00', 2, 15),

('2024-12-16 09:35:00', 5, 1),
('2024-12-17 11:00:00', 3, 6),
('2024-12-18 14:30:00', 4, 3),
('2024-12-19 16:45:00', 2, 8),
('2024-12-20 17:55:00', 1, 12);

SELECT o.ma_don_hang, p.ten_sp, p.gia_sp, o.so_luong
FROM orders o
JOIN product p ON o.ma_sp = p.ma_sp;



