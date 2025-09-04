INSERT INTO customers (username, password, email, phone, status, role)
VALUES ('admin', 'admin123', 'admin@example.com', '0901234567', true, 'ADMIN'),
       ('nguyenvanA', '123456', 'nguyenvana@example.com', '0912345678', true, 'USER'),
       ('tranthib', '654321', 'tranthib@example.com', '0987654321', true, 'USER'),
       ('leminhc', 'abc12345', 'leminhc@example.com', '0931122334', true, 'USER'),
       ('phamquangd', 'pass1234', 'phamquangd@example.com', '0974455667', true, 'USER');

SELECT * FROM customers