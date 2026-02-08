package com.labpractice;
class Book {
    // Fields (attributes of Book)
    int bookId;
    String title;
    String author;
    double price;
    double discountPercentage;

    // Method to calculate discount amount
    double getDiscountAmount() {
        return (price * discountPercentage) / 100;
    }

    // Method to calculate final price
    double getFinalPrice() {
        return price - getDiscountAmount();
    }
    public static void main(String[] args) {
        // Create Book object
        Book myBook = new Book();

        // Set values for fields
        myBook.bookId = 101;
        myBook.title = "Java Programming";
        myBook.author = "James Gosling";
        myBook.price = 500.0;
        myBook.discountPercentage = 10.0;

        // Print details
        System.out.println("Book Details:");
        System.out.println("Book ID: " + myBook.bookId);
        System.out.println("Title: " + myBook.title);
        System.out.println("Author: " + myBook.author);
        System.out.println("Price: " + myBook.price);
        System.out.println("Discount Percentage: " + myBook.discountPercentage + "%");

        // Calculate and display discount
        double discount = myBook.getDiscountAmount();
        double finalPrice = myBook.getFinalPrice();

        System.out.println("Discount Amount: " + discount);
        System.out.println("Final Price After Discount: " + finalPrice);
    }
}
