-- Insert sample categories
INSERT INTO categories (category_id, category_name, icon) VALUES (1, 'Electronics', 'electronics.jpg');
INSERT INTO categories (category_id, category_name, icon) VALUES (2, 'Clothing', 'clothing.jpg');
INSERT INTO categories (category_id, category_name, icon) VALUES (3, 'Books', 'books.jpg');

-- Insert sample products
INSERT INTO products (product_id, product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES (1, 'Smartphone', 100, 599.99, 'smartphone.jpg', 'Latest smartphone model', 0.1, CURRENT_TIMESTAMP(), 1, 1);

INSERT INTO products (product_id, product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES (2, 'Laptop', 50, 999.99, 'laptop.jpg', 'Powerful laptop for work and gaming', 0.05, CURRENT_TIMESTAMP(), 1, 1);

INSERT INTO products (product_id, product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES (3, 'T-shirt', 200, 19.99, 'tshirt.jpg', 'Cotton T-shirt', 0.15, CURRENT_TIMESTAMP(), 1, 2);

INSERT INTO products (product_id, product_name, quantity, unit_price, images, description, discount, create_date, status, category_id)
VALUES (4, 'Java Programming', 30, 49.99, 'javabook.jpg', 'Learn Java programming', 0.2, CURRENT_TIMESTAMP(), 1, 3);
