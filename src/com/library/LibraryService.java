package com.library;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class LibraryService {

    public void viewBooks() {

        try {
            Connection conn = DBConnection.getConnection();

            String query = "SELECT * FROM books";
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("------ BOOK LIST ------");

            while (rs.next()) {

                int id = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int quantity = rs.getInt("quantity");

                Book book = new Book(id, title, author, quantity);
                book.display();
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addBook(String title, String author, int quantity) {

        try {
            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";

            java.sql.PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setInt(3, quantity);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Added Successfully!");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void issueBook(int bookId, int studentId) {

        try {
            Connection conn = DBConnection.getConnection();

            // Step 1: Check book quantity
            String checkQuery = "SELECT quantity FROM books WHERE book_id = ?";
            java.sql.PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
            checkStmt.setInt(1, bookId);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int quantity = rs.getInt("quantity");

                if (quantity > 0) {

                    // Step 2: Insert into issued_books
                    String issueQuery = "INSERT INTO issued_books (book_id, student_id, issue_date) VALUES (?, ?, CURDATE())";
                    java.sql.PreparedStatement issueStmt = conn.prepareStatement(issueQuery);

                    issueStmt.setInt(1, bookId);
                    issueStmt.setInt(2, studentId);
                    issueStmt.executeUpdate();

                    // Step 3: Reduce quantity
                    String updateQuery = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
                    java.sql.PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                    updateStmt.setInt(1, bookId);
                    updateStmt.executeUpdate();

                    System.out.println("Book Issued Successfully!");

                } else {
                    System.out.println("Book Out of Stock!");
                }

            } else {
                System.out.println("Book Not Found!");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void returnBook(int issueId) {

        try {
            Connection conn = DBConnection.getConnection();

            // Step 1: Get book_id from issued_books
            String selectQuery = "SELECT book_id FROM issued_books WHERE issue_id = ? AND return_date IS NULL";
            java.sql.PreparedStatement selectStmt = conn.prepareStatement(selectQuery);
            selectStmt.setInt(1, issueId);

            ResultSet rs = selectStmt.executeQuery();

            if (rs.next()) {

                int bookId = rs.getInt("book_id");

                // Step 2: Update return_date
                String updateReturn = "UPDATE issued_books SET return_date = CURDATE() WHERE issue_id = ?";
                java.sql.PreparedStatement returnStmt = conn.prepareStatement(updateReturn);
                returnStmt.setInt(1, issueId);
                returnStmt.executeUpdate();

                // Step 3: Increase quantity
                String updateQuantity = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
                java.sql.PreparedStatement qtyStmt = conn.prepareStatement(updateQuantity);
                qtyStmt.setInt(1, bookId);
                qtyStmt.executeUpdate();

                System.out.println("Book Returned Successfully!");

            } else {
                System.out.println("Invalid Issue ID or Already Returned!");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}