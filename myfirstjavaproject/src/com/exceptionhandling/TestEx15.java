package com.exceptionhandling;

//
public class TestEx15 {
	public static void main(String[] args) {
		try {
			System.out.println("in try");
			int c = 100 / 2;
			System.out.println("Srikanth".charAt(c));

			System.out.println("Hello");
		}
		// Unreachable catch block for ArithmeticException. It is already handled by the
		// catch block for Exception
//		catch(Exception e) {
//			System.err.println("in Catch E");
//			System.out.println(e.toString());
//		}

		// childrens catch first after parent
		catch (ArithmeticException ae) {
			System.err.println("in catch ae");

		} catch (NullPointerException ne) {
			System.err.println("in catch ne");
		} 
		catch (Exception e) {
			System.err.println("in Catch E");
			System.out.println(e.toString());
		}
//		catch(RuntimeException rn) {
//			
//		}

		System.out.println("main method ended");
		System.out.println("main method ended");

	}

}
