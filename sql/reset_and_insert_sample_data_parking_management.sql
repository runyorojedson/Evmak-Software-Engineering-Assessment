
SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE payments;
TRUNCATE TABLE violations;
TRUNCATE TABLE pricing_rules;
TRUNCATE TABLE parking_sessions;
TRUNCATE TABLE parking_spots;
TRUNCATE TABLE vehicles;
TRUNCATE TABLE parking_facilities;
TRUNCATE TABLE users;

SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO users (username, password_hash, full_name, email, phone_number, role) VALUES
('jdoe', 'hashed_password', 'John Doe', 'jdoe@example.com', '+255700000001', 'USER'),
('asmith', 'hashed_password', 'Alice Smith', 'asmith@example.com', '+255700000002', 'ADMIN');


INSERT INTO vehicles (user_id, plate_number, model, color) VALUES
(1, 'T123ABC', 'Toyota Corolla', 'White'),
(2, 'T456XYZ', 'Honda Civic', 'Black');


INSERT INTO parking_facilities (name, facility_type, address, location_lat, location_lng, hourly_rate, total_spots) VALUES
('Downtown Garage', 'GARAGE', 'Samora Ave, Dar es Salaam', -6.814, 39.288, 1500.0, 100),
('Mlimani Street Parking', 'STREET', 'Mlimani City, Dar es Salaam', -6.770, 39.220, 1000.0, 50);


INSERT INTO parking_spots (facility_id, spot_number, level, status) VALUES
(1, 'A1', '1', 'AVAILABLE'),
(1, 'A2', '1', 'RESERVED'),
(2, 'B1', NULL, 'AVAILABLE');


INSERT INTO parking_sessions (spot_id, vehicle_id, user_id, start_time, end_time, status, duration_minutes) VALUES
(1, 1, 1, '2025-08-01 10:00:00', NULL, 'ACTIVE', NULL),
(2, 2, 2, '2025-08-01 09:00:00', '2025-08-01 10:00:00', 'COMPLETED', 60);


INSERT INTO payments (session_id, reference, amount, currency, method, status, created_at, updated_at) VALUES
(2, 'PAY-0001', 1500.0, 'TZS', 'MOBILE_MONEY', 'SUCCESS', '2025-08-01 08:00:00', '2025-08-01 08:10:00');


INSERT INTO violations (vehicle_id, facility_id, violation_type, fine_amount, issued_at, status) VALUES
(1, 1, 'OVERSTAY', 2000.0, '2025-08-01 09:00:00', 'UNPAID'),
(2, 2, 'NO_PAYMENT', 3000.0, '2025-08-01 09:30:00', 'PAID');


INSERT INTO pricing_rules (facility_id, rule_type, condition_text, multiplier, active) VALUES
(1, 'TIME_BASED', 'If time is between 8am-10am', 1.5, TRUE),
(2, 'DEMAND_BASED', 'If occupancy > 80%', 2.0, FALSE);
