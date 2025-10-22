package com.ecommerce.models;

public class Book extends Product {
    private String author;
    private String isbn;

    public Book(int id, String name, double price, int stockQuantity, String author, String isbn) {
        super(id, name, price, stockQuantity);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public void displayInfo() {
        System.out.println("Book: " + getName() + " by " + author + " (ISBN: " + isbn + "), $" + getPrice());
    }
}
