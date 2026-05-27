-- Library Management System Database Schema
-- This script is optional - Hibernate will auto-create tables
-- Use this if you want to manually create the database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    genre VARCHAR(100),
    INDEX idx_title (title),
    INDEX idx_author (author)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create members table
CREATE TABLE IF NOT EXISTS members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    membership_type VARCHAR(50),
    contact_number VARCHAR(20),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Create loans table
CREATE TABLE IF NOT EXISTS loans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT NOT NULL,
    member_id BIGINT NOT NULL,
    loan_date DATE NOT NULL,
    return_date DATE,
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
    INDEX idx_loan_date (loan_date),
    INDEX idx_return_date (return_date),
    INDEX idx_book_id (book_id),
    INDEX idx_member_id (member_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert sample data (optional)
INSERT INTO books (title, author, genre) VALUES
('The Great Gatsby', 'F. Scott Fitzgerald', 'Classic'),
('To Kill a Mockingbird', 'Harper Lee', 'Classic'),
('1984', 'George Orwell', 'Dystopian'),
('Pride and Prejudice', 'Jane Austen', 'Romance'),
('The Catcher in the Rye', 'J.D. Salinger', 'Classic');

INSERT INTO members (name, membership_type, contact_number) VALUES
('John Doe', 'Premium', '555-1234'),
('Jane Smith', 'Standard', '555-5678'),
('Bob Johnson', 'Premium', '555-9012'),
('Alice Williams', 'Standard', '555-3456');

-- Query examples for testing

-- 1. Get all books currently on loan with member details
SELECT 
    l.id AS loan_id,
    b.title AS book_title,
    m.name AS member_name,
    l.loan_date,
    l.return_date
FROM loans l
JOIN books b ON l.book_id = b.id
JOIN members m ON l.member_id = m.id
WHERE l.return_date IS NULL;

-- 2. Get all books
SELECT * FROM books;

-- 3. Get all members
SELECT * FROM members;

-- 4. Get loan history for a specific book
SELECT 
    l.*,
    m.name AS member_name
FROM loans l
JOIN members m ON l.member_id = m.id
WHERE l.book_id = 1;

-- 5. Get loan history for a specific member
SELECT 
    l.*,
    b.title AS book_title
FROM loans l
JOIN books b ON l.book_id = b.id
WHERE l.member_id = 1;
