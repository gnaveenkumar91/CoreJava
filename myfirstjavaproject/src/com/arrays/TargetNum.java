package com.arrays;

public class TargetNum {

	public static void main(String[] args) {
		int[] num = { 10, 20, 14, 16, 2, 3 };
		int target = 30;
		boolean found = false;
		for (int i = 0; i < num.length; i++) {
			for (int j = i+1; j < num.length; j++) {
				if (num[i] + num[j] == target) {
					System.out.println(num[i] + " + " + num[j] + " = " + target);
					found = true;
				}
			}
			
		}
		if(!found) {
			System.out.println("not pair");
		}

	}

}
