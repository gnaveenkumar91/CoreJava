package com.labpractice;

class Product {
    int id;
    String name;
    double price;
    int quantity;

    // 1. No-arg constructor → default values
    Product() {
        this(0, "Unknown", 50.0, 1); // calls 4-arg constructor
        System.out.println("No-arg constructor");
    }

    // 2. Constructor with id and name → default price & quantity
    Product(int id, String name) {
        this(id, name, 50.0, 1); // calls 4-arg constructor
        System.out.println("Two-arg constructor");
    }

    // 3. Constructor with id, name, and price → quantity defaults to 1
    Product(int id, String name, double price) {
        this(id, name, price, 1); // calls 4-arg constructor
        System.out.println("Three-arg constructor");
    }

    // 4. Constructor with all fields
    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        System.out.println("Four-arg constructor");
    }

    // Method to display product details
    void showProductDetails() {
        System.out.println("****************************");
        System.out.println("Product ID    : " + id);
        System.out.println("Product Name  : " + name);
        System.out.println("Price         : " + price);
        System.out.println("Quantity      : " + quantity);
    }



    public static void main(String[] args) {
        // Case 1: No details given
        Product p1 = new Product();
        p1.showProductDetails();

        // Case 2: Only id and name given
        Product p2 = new Product(101, "Soap");
        p2.showProductDetails();

        // Case 3: id, name, and price given
        Product p3 = new Product(102, "Shampoo", 120.0);
        p3.showProductDetails();

        // Case 4: All details given
        Product p4 = new Product(103, "Rice Bag", 1200.0, 10);
        p4.showProductDetails();
    }
}

