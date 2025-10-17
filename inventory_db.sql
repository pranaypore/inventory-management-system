CREATE DATABASE inventory;
USE inventory;

CREATE TABLE inventory (
    id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100),
    quantity INT,
    price DECIMAL(10,2)
);

INSERT INTO inventory (item_name, quantity, price) VALUES
('Keyboard', 50, 20.50),
('Mouse', 100, 10.00),
('Monitor', 30, 150.00);
