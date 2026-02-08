package com.labpractice;

public class CarRental {
	static public String getWelcomeMessage() {
		return "welcome";
	}
	static public String getCompanyname() {
		return "CarRental";
	}
	static public int getDairyRate() {
		return 1500;
	}
	static public int CalculateBaseCost() {
		int days=3;
		return days*getDairyRate();
	}
	static public int getInsuranceFee() {
		return 500;
	}
	static public int getTotalCost() {
		int total=CalculateBaseCost()+getInsuranceFee();
		return total;
	}

	public static void main(String[] args) {
		
		System.out.println("welcome message : " +getWelcomeMessage());
		System.out.println("company name : " +getCompanyname());
		System.out.println("daily rate : " +getDairyRate());
		System.out.println("BaseCost : " +CalculateBaseCost());
		System.out.println("Insyrance fee : " +getInsuranceFee());
		System.out.println("total cost : " +getTotalCost());

	}

}
