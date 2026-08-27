USE ski_gear_mall;

INSERT INTO sys_user (username, password, phone, email, role, status)
SELECT 'admin', '$2a$10$MhqorEPKNnhvPsWBBdYtTuZUs2ZkqyIYZwrOCv/ZUeoYXuzlQ/.oi', '13900000000', 'admin@skigear.com', 1, 1
WHERE NOT EXISTS (SELECT 1 FROM sys_user WHERE username = 'admin');

INSERT INTO product_category (name, sort_order, status)
SELECT '滑雪板', 1, 1 WHERE NOT EXISTS (SELECT 1 FROM product_category WHERE name = '滑雪板');
INSERT INTO product_category (name, sort_order, status)
SELECT '滑雪服', 2, 1 WHERE NOT EXISTS (SELECT 1 FROM product_category WHERE name = '滑雪服');
INSERT INTO product_category (name, sort_order, status)
SELECT '头盔护具', 3, 1 WHERE NOT EXISTS (SELECT 1 FROM product_category WHERE name = '头盔护具');
INSERT INTO product_category (name, sort_order, status)
SELECT '雪镜', 4, 1 WHERE NOT EXISTS (SELECT 1 FROM product_category WHERE name = '雪镜');
INSERT INTO product_category (name, sort_order, status)
SELECT '手套', 5, 1 WHERE NOT EXISTS (SELECT 1 FROM product_category WHERE name = '手套');

INSERT INTO product (category_id, name, brand, price, stock, sales, main_image, description, specification, target_user, status)
SELECT c.id, 'All Mountain 专业滑雪板', 'SnowPro', 1999.00, 35, 0, '/images/ski-board.jpg',
       '适合全山地滑行的专业滑雪板。', '成人 / 160cm', '中高级滑雪爱好者', 1
FROM product_category c
WHERE c.name = '滑雪板'
  AND NOT EXISTS (SELECT 1 FROM product WHERE name = 'All Mountain 专业滑雪板');

INSERT INTO product (category_id, name, brand, price, stock, sales, main_image, description, specification, target_user, status)
SELECT c.id, '防风保暖滑雪服', 'SnowPeak', 899.00, 58, 0, '/images/ski-jacket.jpg',
       '防风、防水、保暖，适合雪场运动。', '成人 / 多尺码', '滑雪初学者及进阶用户', 1
FROM product_category c
WHERE c.name = '滑雪服'
  AND NOT EXISTS (SELECT 1 FROM product WHERE name = '防风保暖滑雪服');

INSERT INTO product (category_id, name, brand, price, stock, sales, main_image, description, specification, target_user, status)
SELECT c.id, '高清防雾雪镜', 'SnowView', 299.00, 86, 0, '/images/ski-goggles.jpg',
       '高清镜片，具备防雾和防紫外线功能。', '通用 / UV400', '所有滑雪用户', 1
FROM product_category c
WHERE c.name = '雪镜'
  AND NOT EXISTS (SELECT 1 FROM product WHERE name = '高清防雾雪镜');
