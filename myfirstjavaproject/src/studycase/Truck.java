package studycase;

import java.util.Scanner;

public class Truck extends Vehicle {
    double loadCapacity;

    Truck(String vehicleNumber, String brand, double pricePerDay, double loadCapacity) {
        super(vehicleNumber, brand, pricePerDay);
        this.loadCapacity = loadCapacity;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
    }

    @Override
    double calculateRent(int days) {
        System.out.println("Calculating rent for Truck...");
        return pricePerDay * days;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Truck Rental System ===");
        System.out.print("Enter Vehicle Number: ");
        String number = sc.next();

        System.out.print("Enter Brand: ");
        String brand = sc.next();

        System.out.print("Enter Price per Day: ");
        double price = sc.nextDouble();

        System.out.print("Enter Load Capacity (in tons): ");
        double capacity = sc.nextDouble();

        Truck truck = new Truck(number, brand, price, capacity);

        System.out.print("Enter number of rental days: ");
        int days = sc.nextInt();

        System.out.println("\n=== Truck Details ===");
        truck.displayDetails();
        double rent = truck.calculateRent(days);
        System.out.println("Total Rent for " + days + " days: " + rent);

        sc.close();
    }
}

