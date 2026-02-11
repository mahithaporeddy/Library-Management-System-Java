package com.library;

public class Book {
	 private int bookId;
	    private String title;
	    private String author;
	    private int quantity;

	    public Book(int bookId, String title, String author, int quantity) {
	        this.bookId = bookId;
	        this.title = title;
	        this.author = author;
	        this.quantity = quantity;
	    }

	    public void display() {
	        System.out.println("ID: " + bookId +
	                " | Title: " + title +
	                " | Author: " + author +
	                " | Quantity: " + quantity);
	    }
}
