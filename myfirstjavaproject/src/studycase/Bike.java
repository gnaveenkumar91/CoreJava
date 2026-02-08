package studycase;


import java.util.Scanner;

public class Bike extends Vehicle {
    boolean hasGear;

    Bike(String vehicleNumber, String brand, double pricePerDay, boolean hasGear) {
        super(vehicleNumber, brand, pricePerDay);
        this.hasGear = hasGear;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Has Gear: " + (hasGear ? "Yes" : "No"));
    }

    @Override
    double calculateRent(int days) {
        System.out.println("Calculating rent for Bike...");
        return pricePerDay * days;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Bike Rental System ===");
        System.out.print("Enter Vehicle Number: ");
        String number = sc.next();

        System.out.print("Enter Brand: ");
        String brand = sc.next();

        System.out.print("Enter Price per Day: ");
        double price = sc.nextDouble();

        System.out.print("Does the bike have gear? (true/false): ");
        boolean hasGear = sc.nextBoolean();

        Bike bike = new Bike(number, brand, price, hasGear);

        System.out.print("Enter number of rental days: ");
        int days = sc.nextInt();

        System.out.println("\n=== Bike Details ===");
        bike.displayDetails();
        double rent = bike.calculateRent(days);
        System.out.println("Total Rent for " + days + " days: " + rent);

        sc.close();
    }
}

