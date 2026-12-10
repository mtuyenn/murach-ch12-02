CREATE DATABASE IF NOT EXISTS murach
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE murach;

CREATE TABLE IF NOT EXISTS User (
    UserID INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    Email VARCHAR(50),
    FirstName VARCHAR(50),
    LastName VARCHAR(50)
);

INSERT INTO User (Email, FirstName, LastName) VALUES
    ('jsmith@gmail.com', 'John', 'Smith'),
    ('andi@murach.com', 'Andrea', 'Steelman'),
    ('joelmurach@yahoo.com', 'Joel', 'Murach');
