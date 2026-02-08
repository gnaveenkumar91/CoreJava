package com.logicalstatements1.loopspatterns;

public class TestPTDemo7 {

	void main() {
		System.out.println("main mehtod started");
		for(int i=1;i<=6;i++) {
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
