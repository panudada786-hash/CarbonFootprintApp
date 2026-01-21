INSERT INTO users (id, name, email, password, created_at) VALUES (7, 'Eco Warrior', 'test@example.com', 'password', CURRENT_TIMESTAMP);

INSERT INTO carbon_logs (id, carbon_amount, log_date, user_id) VALUES (1, 45.2, DATEADD('DAY', -2, CURRENT_DATE), 7);
INSERT INTO carbon_logs (id, carbon_amount, log_date, user_id) VALUES (2, 38.5, DATEADD('DAY', -1, CURRENT_DATE), 7);
INSERT INTO carbon_logs (id, carbon_amount, log_date, user_id) VALUES (3, 42.1, CURRENT_DATE, 7);

INSERT INTO marketplace (id, item_name, price, description, item_type) VALUES (1, 'Organic Cotton Tote', 15.0, 'Durable and sustainable cotton bag', 'Product');
INSERT INTO marketplace (id, item_name, price, description, item_type) VALUES (2, 'Solar Phone Charger', 45.0, 'Charge your devices with the sun', 'Electronics');
INSERT INTO marketplace (id, item_name, price, description, item_type) VALUES (3, 'Bamboo Toothbrush Set', 12.0, 'Pack of 4 biodegradable toothbrushes', 'Home');

INSERT INTO goals (id, target_carbon, current_carbon, progress_percent, status, created_at, user_id) VALUES (1, 50.0, 42.1, 84.2, 'IN_PROGRESS', CURRENT_TIMESTAMP, 7);

INSERT INTO users (id, name, email, password, created_at) VALUES (8, 'Jane Green', 'jane@example.com', 'password', CURRENT_TIMESTAMP);
INSERT INTO users (id, name, email, password, created_at) VALUES (9, 'Bob Leaf', 'bob@example.com', 'password', CURRENT_TIMESTAMP);

INSERT INTO badges (id, badge_name, description, awarded_at, user_id) VALUES (1, 'Early Adopter', 'Joined during the first week', CURRENT_TIMESTAMP, 7);
INSERT INTO badges (id, badge_name, description, awarded_at, user_id) VALUES (2, 'Low Footprint', 'Kept footprint below 40kg for 3 days', CURRENT_TIMESTAMP, 8);
