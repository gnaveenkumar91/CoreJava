package com.logicalstatements1.loopspatterns;

public class Testptdemo8 {

	public static void main(String[] args) {
		for (int i = 1; i <= 6; i++) {
			// print spaces
			for (int j = 6; j > i; j--) {
				System.out.print(" ");
			}
			// print stars
			for (int k = 1; k <= i; k++) {
				System.out.print("*");
			}
			// move to next line
			System.out.println();
		}
		for(int i=2;i<=6;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int k=6;k>=i;k--) {
				System.out.print("*");
				
			}
			System.out.println();
		}
      

	}

}
