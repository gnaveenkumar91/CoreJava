package studycase;

public class Vehicle {
    String vehicleNumber;
    String brand;
    double pricePerDay;

    Vehicle(String vehicleNumber, String brand, double pricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
    }

    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Price per Day: " + pricePerDay);
    }

    double calculateRent(int days) {
        return pricePerDay * days;
    }
}
