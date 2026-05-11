INSERT INTO students(full_name, email, enrollment_date, active) VALUES
('Anna Rossi', 'anna.rossi@example.com', DATE '2023-09-10', TRUE),
('Luca Bianchi', 'luca.bianchi@example.com', DATE '2023-09-10', TRUE),
('Giulia Verdi', 'giulia.verdi@example.com', DATE '2024-01-12', TRUE),
('Marco Neri', 'marco.neri@example.com', DATE '2022-10-02', FALSE);

INSERT INTO courses(title, category, max_seats, created_at, active) VALUES
('SQL Avanzato', 'DATABASE', 2, DATE '2024-09-01', TRUE),
('Java REST', 'BACKEND', 3, DATE '2024-09-05', TRUE),
('Frontend Essentials', 'FRONTEND', 4, DATE '2024-09-07', TRUE),
('Legacy SOAP', 'INTEGRATION', 1, DATE '2023-02-01', FALSE);

INSERT INTO enrollments(student_id, course_id, enrolled_at, status) VALUES
(1, 1, CURRENT_TIMESTAMP, 'ACTIVE'),
(2, 1, CURRENT_TIMESTAMP, 'ACTIVE'),
(1, 2, CURRENT_TIMESTAMP, 'ACTIVE'),
(3, 2, CURRENT_TIMESTAMP, 'CANCELLED'),
(4, 3, CURRENT_TIMESTAMP, 'ACTIVE');
