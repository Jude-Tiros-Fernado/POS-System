CREATE DATABASE IF NOT EXISTS pos_system_dsmp6;
USE pos_system_dsmp6;
CREATE TABLE IF NOT EXISTS user(
    user_id VARCHAR(45) PRIMARY KEY,
    email VARCHAR(88) UNIQUE,show
    display_name VARCHAR(45) NOT NULL,
    conatact_number VARCHAR(20) NOT NULL,
    password VARCHAR(255)
);