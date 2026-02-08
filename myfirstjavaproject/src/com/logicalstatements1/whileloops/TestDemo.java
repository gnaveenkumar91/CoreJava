package com.logicalstatements1.whileloops;

public class TestDemo {

	public static void main(String[] args) {
		int k=5;
		for(int i=1;i<=k;i++) {
			for(int j=1;j<=k;j++) {
				if(i==k/2+1 || j==k/2+1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}

}
