package com.exceptionhandling;

//Dependency Problem-->second part depending the first part of code
public class TestEx14 {

	public static void main(String[] args) {
		try {
			System.out.println("in try");
			int c = 100 / 9;//firstpart
			System.out.println("Srikanth".charAt(c));//secondpart

			System.out.println("Hello");
		} 
		
		catch (ArithmeticException ae) {
			System.err.println("in catch ae");

		} 
		catch (NullPointerException ne) {
			System.err.println("in catch ne");
		}
//		catch (StringIndexOutOfBoundsException e) {
//		    System.err.println("String index problem");
//		}
		catch(Exception e) {
			System.err.println("in Catch E");
			System.out.println(e.toString());
		}
		System.out.println("main method ended");
		System.out.println("main method ended");

	}

}
