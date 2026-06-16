select * from users


                  INSERT INTO users (email, password, phone, role) VALUES
    ('admin@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0909000001', 'ADMIN'),
    ('staff@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0909000002', 'STAFF'),
    ('customer@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0909000003', 'CUSTOMER');


SELECT id, email, role FROM users;

-- Cập nhật mật khẩu admin về định dạng BCrypt chuẩn của chuỗi "123456"
UPDATE users
SET password = '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy'
WHERE email = 'admin@gmail.com';

SET FOREIGN_KEY_CHECKS = 0;

INSERT INTO users (email, password, phone, role) VALUES
                                                     ('admin@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0999999999', 'ADMIN'),
                                                     ('staff@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0888888888', 'STAFF'),
                                                     ('customer@gmail.com', '$2a$10$7vnL8xAqprqMqRueOC6J9e3k5iV29Q/n8u/S0.e.1nC.13L1JqEuy', '0123456789', 'CUSTOMER');


SELECT email, password FROM users WHERE email = 'admin@gmail.com';

UPDATE users SET role = 'ADMIN' WHERE email = 'vitle@gmail.com';

