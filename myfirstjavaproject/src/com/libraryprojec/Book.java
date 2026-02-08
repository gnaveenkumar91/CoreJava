package com.libraryprojec;

public class Book extends LibraryItem {
	private String author;

    public Book(int id, String tittle, String author) {
        super(id, tittle);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    // Polymorphism — method overriding
    @Override
    public void showDetails() {
        System.out.println(getId() + " | " + getTittle() + " | " + author + " | Issued: " + isIssued());
    }
}
