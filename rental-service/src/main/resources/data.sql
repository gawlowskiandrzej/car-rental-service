INSERT INTO cars (car_id, brand, model, image_url, price, is_car_reserved, car_type)
VALUES
(nextval('car_id_seq'), 'BMW', '320d', 'https://example.com/bmw.jpg', 250.00, false, 0),
(nextval('car_id_seq'), 'Audi', 'A4', 'https://example.com/audi.jpg', 230.00, false, 1),
(nextval('car_id_seq'), 'Toyota', 'Corolla', 'https://example.com/toyota.jpg', 150.00, false, 2);