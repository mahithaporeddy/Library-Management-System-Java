-- Create Database
CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Students Table
CREATE TABLE `students` (
   `student_id` int NOT NULL AUTO_INCREMENT,
   `name` varchar(100) DEFAULT NULL,
   `email` varchar(100) DEFAULT NULL,
   PRIMARY KEY (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Books Table
CREATE TABLE `books` (
   `book_id` int NOT NULL AUTO_INCREMENT,
   `title` varchar(100) DEFAULT NULL,
   `author` varchar(100) DEFAULT NULL,
   `quantity` int DEFAULT NULL,
   PRIMARY KEY (`book_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Issued Books Table
CREATE TABLE `issued_books` (
   `issue_id` int NOT NULL AUTO_INCREMENT,
   `book_id` int DEFAULT NULL,
   `student_id` int DEFAULT NULL,
   `issue_date` date DEFAULT NULL,
   `return_date` date DEFAULT NULL,
   PRIMARY KEY (`issue_id`),
   FOREIGN KEY (`book_id`) REFERENCES `books` (`book_id`),
   FOREIGN KEY (`student_id`) REFERENCES `students` (`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Sample Data
INSERT INTO students (name, email)
VALUES 
('Mahitha', 'mahitha@email.com'),
('Rahul', 'rahul@email.com');

INSERT INTO books (title, author, quantity)
VALUES 
('Java Programming', 'James Gosling', 5),
('Clean Code', 'Robert C. Martin', 3);