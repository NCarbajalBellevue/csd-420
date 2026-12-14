
-- Name: Natalia Carbajal
-- Date: December 13, 2026
-- Assignment: Module 10.2
-- Description:
-- This script creates the fans table and inserts sample
-- records for testing the CarbajalStoreData Java application.
-- This script is run separately from the Java program.

-- Select the database
USE databasedb;

-- Create the fans table with the required fields
CREATE TABLE fans (
    ID INT PRIMARY KEY,
    firstname VARCHAR(25),
    lastname VARCHAR(25),
    favoriteteam VARCHAR(25)
);

-- Insert sample fan records for testing
INSERT INTO fans (ID, firstname, lastname, favoriteteam)
VALUES
(1, 'Alex', 'Johnson', 'Lakers'),
(2, 'Maria', 'Garcia', 'Dodgers'),
(3, 'Chris', 'Smith', 'Warriors');

-- Display the records to verify that the data was inserted
SELECT * FROM fans;