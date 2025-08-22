BEGIN TRANSACTION;
--ROLLBACK;
-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS users,vehicle,estimate,service CASCADE;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
user_id SERIAL,
username varchar(50) NOT NULL UNIQUE,
password_hash varchar(200) NOT NULL,
role varchar(50) NOT NULL,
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
