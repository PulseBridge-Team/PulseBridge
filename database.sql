CREATE DATABASE IF NOT EXISTS pulsebridge_db;
USE pulsebridge_db;

-- Spring Boot / Hibernate creates and updates the tables from the Java entities.
-- The user_accounts table is created automatically and stores BCrypt password hashes.
-- Do not insert plain-text passwords into this table.
