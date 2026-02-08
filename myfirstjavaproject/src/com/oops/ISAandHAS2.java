package com.oops;
class Vehicle7{
	void start() {
		System.out.println("vehicle start");
	}
}
class Car extends Vehicle7{
	Engine eg=new Engine();
	void drive() {
		System.out.println("car is drivng");
	}
}
class Engine{
	void run() {
		System.out.println("engine running");
	}
}

public class ISAandHAS2 {

	public static void main(String[] args) {
		Car c=new Car();
		c.start();
		c.drive();
		c.eg.run();
		

	}

}
