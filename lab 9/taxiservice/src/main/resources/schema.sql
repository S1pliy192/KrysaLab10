CREATE TABLE IF NOT EXISTS drivers (
                                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       full_name VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    rating DOUBLE DEFAULT 5.0
    );

CREATE TABLE IF NOT EXISTS cars (
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    model VARCHAR(255) NOT NULL,
    license_plate VARCHAR(50) NOT NULL,
    driver_id BIGINT,
    FOREIGN KEY (driver_id) REFERENCES drivers(id)
    );

CREATE TABLE IF NOT EXISTS orders (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      client_name VARCHAR(255),
    address VARCHAR(255),
    price DOUBLE,
    car_id BIGINT,
    FOREIGN KEY (car_id) REFERENCES cars(id)
    );

INSERT INTO drivers (full_name, phone, rating) VALUES ('Петро Таксист', '+380501112233', 4.9);
INSERT INTO cars (model, license_plate, driver_id) VALUES ('Toyota Camry', 'BC5555AI', 1);