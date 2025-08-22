-- database m2_final_project
BEGIN TRANSACTION;
--ROLLBACK;
-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS users,vehicle,estimate,service,review CASCADE;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
user_id SERIAL,
username varchar(50) NOT NULL UNIQUE,
password_hash varchar(200) NOT NULL,
role varchar(50) NOT NULL,
full_name varchar(250) NOT NULL,
phone_number varchar (15) NOT NULL,
email varchar(150) NOT NULL,
street_address varchar(150) NOT NULL,
city varchar(150) NOT NULL,
state varchar(150) NOT NULL,
zip_code varchar NOT NULL,
CONSTRAINT PK_user PRIMARY KEY (user_id)
);

CREATE TABLE vehicle(
vehicle_id SERIAL,
user_id INT NOT NULL,
vehicle_type VARCHAR(25) NOT NULL,
CONSTRAINT pk_vehicle PRIMARY KEY(vehicle_id),
CONSTRAINT fk_vehicle_users FOREIGN KEY(user_id) REFERENCES users(user_id)
);

CREATE TABLE service(
service_id SERIAL,
service_type VARCHAR(50) NOT NULL,
service_rate_hourly DECIMAL NOT NULL,
service_components VARCHAR(500) NOT NULL,
service_description VARCHAR(250) NOT NULL,
service_price_statement VARCHAR(150) NOT NULL,
CONSTRAINT pk_service PRIMARY KEY(service_id)
);

CREATE TABLE estimate(
estimate_id SERIAL,
user_id INT NOT NULL,
vehicle_id INT NOT NULL,
service_id INT NOT NULL,
service_date DATE NOT NULL,
labor_cost DECIMAL NOT NULL,
CONSTRAINT pk_estimate PRIMARY KEY(estimate_id),
CONSTRAINT fk_estimate_v FOREIGN KEY(vehicle_id) REFERENCES vehicle(vehicle_id),
CONSTRAINT fk_estimate_u FOREIGN KEY(user_id) REFERENCES users(user_id)
);

CREATE TABLE review(
review_id SERIAL,
username VARCHAR(25) NOT NULL,
service_type VARCHAR NOT NULL,
description VARCHAR(200),
CONSTRAINT pk_review PRIMARY KEY(review_id),
CONSTRAINT fk_username_u FOREIGN KEY(username) REFERENCES users(username)
);

-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************

-- Users
-- Password for all users is password
--Inserting users
 INSERT INTO users (username, password_hash, role, full_name, phone_number, email, street_address, city, state, zip_code) VALUES
 ('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER', 'Default User', '214-555-0100', 'user@example.com', '123 Main St', 'Dallas', 'TX', '75201'),
 ('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN', 'Admin User', '214-555-0101', 'admin@example.com', '456 Commerce St', 'Fort Worth', 'TX', '76102'),
 ('alex.brown','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER', 'Alex Brown', '682-555-0110', 'alex.brown@example.com', '789 Legacy Dr', 'Plano', 'TX', '75024'),
 ('emily.nguyen', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Emily Nguyen', '972-555-0123', 'emily.nguyen@example.com', '321 Parkwood Ln', 'Garland', 'TX', '75044'),
 ('john.smith', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'John Smith', '469-555-0134', 'john.smith@example.com', '555 Briarwood Dr', 'Arlington', 'TX', '76010'),
 ('sarah.jones', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Sarah Jones', '817-555-0145', 'sarah.jones@example.com', '212 Oak Bend Trl', 'Frisco', 'TX', '75033'),
 ('alex.morgan', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Alex Morgan', '214-555-0156', 'alex.morgan@example.com', '88 Canyon Dr', 'Irving', 'TX', '75062'),
 ('brian.lee', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Brian Lee', '972-555-0167', 'brian.lee@example.com', '149 Creekside Way', 'McKinney', 'TX', '75070'),
 ('olivia.nguyen', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Olivia Nguyen', '682-555-0178', 'olivia.nguyen@example.com', '190 Forest Ridge Dr', 'Grand Prairie', 'TX', '75050'),
 ('david.clark', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'David Clark', '469-555-0189', 'david.clark@example.com', '210 Maple Hollow Ln', 'Carrollton', 'TX', '75007'),
 ('megan.hall', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_EMPLOYEE', 'Megan Hall', '817-555-0190', 'megan.hall@example.com', '305 Rolling Hills Dr', 'Denton', 'TX', '76201'),
 ('chris.adams', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem', 'ROLE_USER', 'Chris Adams', '214-555-0191', 'chris.adams@example.com', '410 River Birch Ln', 'Lewisville', 'TX', '75067');


--Inserting vehicles
INSERT INTO vehicle (user_id, vehicle_type) VALUES
(1, 'SUV'),
(4, 'Sedan'),
(4, 'Truck'),
(5, 'SUV'),
(5, 'Sedan'),
(5, 'Truck'),
(5, 'SUV'),
(6, 'Truck'),
(7, 'Sedan'),
(8, 'SUV'),
(9, 'Truck'),
(10, 'Sedan'),
(11, 'SUV'),
(1, 'Truck'),
(2, 'Sedan'),
(4, 'SUV'),
(6, 'Sedan'),
(7, 'SUV'),
(8, 'Truck'),
(10, 'Sedan');

-- Inserting services
INSERT INTO service (service_type, service_rate_hourly, service_components, service_description, service_price_statement)
VALUES
('Exterior Reset', 25,
    'Foam covered detailed hand wash.Paint sealant for protection and longer lasting clean.Complete wheel and tire cleaning and dressing for a fresh, bold, look.Glass, grill, cracks and crevices cleaned for a sleek look in every detail.',
    'Not just a quick wash, but a preservation of your vehicle, satisfaction, and peace of mind!',
    'Exterior cleaning starting at'),
('Interior Refresh', 35,
    'Cloth shampoo and stain removal to get rid of oil, grease, grime and odors.Leather cleaning and conditioning for UV protection without that greasy shine.Glass, vinyl, rubber, trim and door jambs scrubbed clean.Dash, center console and steering wheel cleaned to restore elegance of your ride.',
    'A deep reset to remove odors, stains and soiling from every crack and crevice of your interior surfaces!',
    'Interior cleaning starting at'),
('Complete Detail', 45,
    'All interior and exterior services included.Get a top to bottom make over for your ride with awesome savings on the side.Additional hour of focused cleaning for your booking to guarantee we wash away all of your concerns.VIP scheduling and customer care for a stress free experience.',
    'Let us take your vehicle through a complete make over! Removing lingering stains and odors from your interior to eliminating the bug guts and dirt dimming your paint''s shine!',
    'Complete details starting at'),
('Paint Correction', 65, 'Restoring and protecting your paint through polishing, buffing, and ceramic coding.Prebook at discounted rates.Currently training associates.','Coming Soon!','Call for pricing!');

--Inserting estimates
INSERT INTO estimate (user_id, vehicle_id, service_id, service_date, labor_cost) VALUES
(1, 1, 1, '2021-04-10', 100.00),
(4, 2, 2, '2022-06-15', 140.00),
(4, 3, 3, '2023-03-18', 160.00),
(5, 4, 1, '2020-11-05', 110.00),
(5, 5, 2, '2021-08-12', 130.00),
(5, 6, 3, '2022-09-18', 150.00),
(5, 7, 4, '2023-03-30', 170.00),
(6, 8, 1, '2020-05-25', 120.00),
(7, 9, 2, '2021-04-10', 100.00),
(8, 10, 3, '2024-07-14', 180.00),
(9, 11, 4, '2023-12-01', 160.00),
(10, 12, 1, '2020-02-29', 115.00),
(11, 13, 2, '2023-11-11', 125.00),
(1, 14, 3, '2021-12-12', 140.00),
(2, 15, 4, '2022-08-08', 135.00),
(4, 16, 1, '2024-05-01', 175.00),
(6, 17, 2, '2023-04-04', 145.00),
(7, 18, 3, '2022-06-01', 155.00),
(8, 19, 4, '2021-09-09', 165.00),
(10, 20, 1, '2022-10-10', 150.00);

-- Reviews for 'Exterior Reset'
INSERT INTO review (username, service_type, description) VALUES
('alex.brown', 'Exterior Reset', 'My car has never looked better. Super glossy finish!'),
('emily.nguyen', 'Exterior Reset', 'Incredible attention to detail. Wheels are spotless.');

-- Reviews for 'Interior Refresh'
INSERT INTO review (username, service_type, description) VALUES
('john.smith', 'Interior Refresh', 'Interior smells fresh and seats look new.'),
('sarah.jones', 'Interior Refresh', 'Amazing job removing pet hair and stains.');

-- Reviews for 'Complete Detail'
INSERT INTO review (username, service_type, description) VALUES
('alex.morgan', 'Complete Detail', 'Top-tier service. Like driving a new car.'),
('brian.lee', 'Complete Detail', 'Best full detail I’ve ever received. Worth every dollar.');

-- Reviews for 'Paint Correction'
INSERT INTO review (username, service_type, description) VALUES
('olivia.nguyen', 'Paint Correction', 'Deep scratches gone. Paint looks flawless.'),
('david.clark', 'Paint Correction', 'Looks like I just bought it from the showroom.');


COMMIT TRANSACTION;