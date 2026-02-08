package com.labpractice;

public class CampoudInterest1 {
	
    static double principal = 5000;               
    static double rate = 5;                       
    static double time = 3;                      

    // Formula: A = P * (1 + R/100)^T
    static double amount = principal * Math.pow((1 + rate / 100), time);
    // Compound Interest = A - P
    static double compoundInterest = amount - principal;  

	public static void main(String[] args) {
   

 
        System.out.println("Principal: " + principal);  
        System.out.println("Rate of Interest: " + rate + "%"); 
        System.out.println("Time: " + time + " years"); 
        System.out.println("Final Amount (A) is: " + amount); 
        System.out.println("Compound Interest (CI) is: " + compoundInterest); 

	}

}
