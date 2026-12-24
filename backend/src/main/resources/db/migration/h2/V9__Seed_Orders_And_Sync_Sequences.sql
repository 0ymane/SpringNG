-- -----------------------------------------------------
-- Dummy Addresses & Sample Orders
-- -----------------------------------------------------
INSERT INTO addresses (id, city, country, state, street, zip_code) VALUES
  (1, 'Austin', 'United States', 'Texas', '742 Evergreen Terrace', '78701'),
  (2, 'Seattle', 'United States', 'Washington', '1201 Third Ave', '98101'),
  (3, 'Denver', 'United States', 'Colorado', '1600 Broadway', '80202'),
  (4, 'Sao Paulo', 'Brazil', 'Sao Paulo', 'Avenida Paulista 1000', '01310-100'),
  (5, 'Toronto', 'Canada', 'Ontario', '350 King St W', 'M5V 3X9'),
  (6, 'Berlin', 'Germany', 'Berlin', 'Unter den Linden 10', '10117');

INSERT INTO orders (id, order_tracking_number, total_quantity, total_price, status, date_created, last_updated, user_id, shipping_address_id, billing_address_id) VALUES
  (1, 'ORD-2026-1001', 2, 40.98, 'COMPLETED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 1, 1, 1),
  (2, 'ORD-2026-1002', 2, 35.98, 'SHIPPED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 2, 2, 2),
  (3, 'ORD-2026-1003', 3, 54.97, 'COMPLETED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 1, 1, 3),
  (4, 'ORD-2026-1004', 4, 81.96, 'SHIPPED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 1, 3, 3),
  (5, 'ORD-2026-1005', 2, 36.98, 'PENDING', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 1, 1, 1),
  (6, 'ORD-2026-1006', 3, 61.97, 'COMPLETED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 2, 2, 2),
  (7, 'ORD-2026-1007', 3, 54.97, 'AWAITING_SHIPMENT', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 2, 5, 5),
  (8, 'ORD-2026-1008', 2, 31.98, 'CANCELLED', CURRENT_TIMESTAMP(6), CURRENT_TIMESTAMP(6), 1, 4, 4);

INSERT INTO order_items (id, image_url, unit_price, quantity, product_id, order_id) VALUES
  (1, 'assets/images/products/books/book-luv2code-1008.png', 25.99, 1, 8, 1),
  (2, 'assets/images/products/books/book-luv2code-1000.png', 14.99, 1, 1, 1),
  (3, 'assets/images/products/coffeemugs/coffeemug-luv2code-1000.png', 18.99, 1, 25, 2),
  (4, 'assets/images/products/luggagetags/luggagetag-luv2code-1000.png', 16.99, 1, 75, 2),
  (5, 'assets/images/products/mousepads/mousepad-luv2code-1000.png', 17.99, 2, 50, 3),
  (6, 'assets/images/products/coffeemugs/coffeemug-luv2code-1005.png', 18.99, 1, 30, 3),
  (7, 'assets/images/products/books/book-luv2code-1001.png', 19.99, 1, 100, 4),
  (8, 'assets/images/products/books/book-luv2code-1016.png', 27.99, 1, 16, 4),
  (9, 'assets/images/products/luggagetags/luggagetag-luv2code-1018.png', 16.99, 2, 93, 4),
  (10, 'assets/images/products/coffeemugs/coffeemug-luv2code-1016.png', 18.99, 1, 41, 5),
  (11, 'assets/images/products/mousepads/mousepad-luv2code-1016.png', 17.99, 1, 66, 5),
  (12, 'assets/images/products/books/book-luv2code-1020.png', 19.99, 1, 20, 6),
  (13, 'assets/images/products/books/book-luv2code-1005.png', 23.99, 1, 5, 6),
  (14, 'assets/images/products/mousepads/mousepad-luv2code-1023.png', 17.99, 1, 73, 6),
  (15, 'assets/images/products/luggagetags/luggagetag-luv2code-1024.png', 16.99, 1, 99, 7),
  (16, 'assets/images/products/coffeemugs/coffeemug-luv2code-1024.png', 18.99, 2, 49, 7),
  (17, 'assets/images/products/books/book-luv2code-1024.png', 16.99, 1, 24, 8),
  (18, 'assets/images/products/books/book-luv2code-1006.png', 14.99, 1, 6, 8);

-- -----------------------------------------------------
-- Sync H2 identity sequences past seeded IDs
-- -----------------------------------------------------
ALTER TABLE addresses ALTER COLUMN id RESTART WITH 10;
ALTER TABLE users ALTER COLUMN id RESTART WITH 10;
ALTER TABLE roles ALTER COLUMN id RESTART WITH 10;
ALTER TABLE users_roles ALTER COLUMN id RESTART WITH 10;
ALTER TABLE countries ALTER COLUMN id RESTART WITH 20;
ALTER TABLE states ALTER COLUMN id RESTART WITH 300;
ALTER TABLE product_categories ALTER COLUMN id RESTART WITH 20;
ALTER TABLE products ALTER COLUMN id RESTART WITH 200;
ALTER TABLE orders ALTER COLUMN id RESTART WITH 20;
ALTER TABLE order_items ALTER COLUMN id RESTART WITH 30;
