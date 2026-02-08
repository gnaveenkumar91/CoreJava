package com.constractors;

// Base class
class Vehicle2 {
    String type;

    // Constructor with parameter
    Vehicle2(String type) {
        this.type = type;
        System.out.println("Vehicle constructor called, type = " + type);
    }
}

// Subclass of Vehicle
class Car2 extends Vehicle2 {
    String brand;

    // Constructor with parameters
    Car2(String type, String brand) {
        super(type); // Call parent (Vehicle) constructor
        this.brand = brand;
        System.out.println("Car constructor called, brand = " + brand);
    }
}

// Subclass of Car
class ElectricCar extends Car2 {
    int batteryCapacity;

    // Constructor with parameters
    ElectricCar(String type, String brand, int batteryCapacity) {
        super(type, brand); // Call parent (Car) constructor
        this.batteryCapacity = batteryCapacity;
        System.out.println("ElectricCar constructor called, batteryCapacity = " + batteryCapacity + " kWh");
    }
}

// Test class
public class TestChaining {
    public static void main(String[] args) {
        System.out.println("Creating ElectricCar object...\n");
        ElectricCar ec = new ElectricCar("Four Wheeler", "Tesla", 100);
    }
}
