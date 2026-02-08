package studycase;

import java.util.Scanner;

public class Car extends Vehicle {
    int numberOfSeats;

    Car(String vehicleNumber, String brand, double pricePerDay, int numberOfSeats) {
        super(vehicleNumber, brand, pricePerDay);
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Seats: " + numberOfSeats);
    }

    @Override
    double calculateRent(int days) {
        System.out.println("Calculating rent for Car...");
        return pricePerDay * days;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Car Rental System ===");
        System.out.print("Enter Vehicle Number: ");
        String number = sc.next();

        System.out.print("Enter Brand: ");
        String brand = sc.next();

        System.out.print("Enter Price per Day: ");
        double price = sc.nextDouble();

        System.out.print("Enter Number of Seats: ");
        int seats = sc.nextInt();

        Car car = new Car(number, brand, price, seats);

        System.out.print("Enter number of rental days: ");
        int days = sc.nextInt();

        System.out.println("\n=== Car Details ===");
        car.displayDetails();
        double rent = car.calculateRent(days);
        System.out.println("Total Rent for " + days + " days: " + rent);

        sc.close();
    }
}

