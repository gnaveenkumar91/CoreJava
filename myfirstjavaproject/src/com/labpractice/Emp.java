package com.labpractice;
import java.util.Scanner;

public class Emp {
	String EmployeeName;
	boolean hasAccessCard;
	boolean biometricMatch;
	boolean isBlacklisted;
	boolean doorHasPower;
	Emp(String EmployeeName,boolean hasAccessCard,boolean biometricMatch,boolean isBlacklisted,boolean doorHasPower){
		this.EmployeeName=EmployeeName;
		this.hasAccessCard=hasAccessCard;
		this.biometricMatch=biometricMatch;
		this.isBlacklisted=isBlacklisted;
		this.doorHasPower=doorHasPower;
		
		
	}
	boolean canAccess() {
		return hasAccessCard && biometricMatch &&!isBlacklisted && doorHasPower;
	}
	void displayResult() {
		//String a=canAccess()?"access granted":"access fail";
//		System.out.println("access granted");
		
		System.out.println(": " + canAccess());
		String a=canAccess()?"access granted":"access fail";
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the name" );
		String name=sc.next();
		
		System.out.println("hasAccessCard : (true/false)");
		boolean card=sc.nextBoolean();
		
		System.out.println("biometricMatch : (true/false)");
	    boolean biometric=sc.nextBoolean();
	    
	    System.out.println("Blacklisted :(true/false)");
	    boolean blacklist=sc.nextBoolean();
	    
	    System.out.println("doorHasPower :(true/false)");
	    boolean doorHasPower=sc.nextBoolean();
		Emp e1=new Emp("EmployeeName",card,biometric,blacklist,doorHasPower);
		e1.displayResult();
		
		

	}

}
