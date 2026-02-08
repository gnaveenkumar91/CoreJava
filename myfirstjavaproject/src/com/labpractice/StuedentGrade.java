package com.labpractice;

import java.util.Scanner;

public class StuedentGrade {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter student marks : ");
		int marks = sc.nextInt();
		String grade = (marks < 0 || marks > 100) ? "invalid"
				: (marks < 100 && marks >= 90) ? "A"
						: (marks < 90 && marks >= 75) ? "B+"
								: (marks < 75 && marks >= 50) ? "B" : (marks < 50 && marks >= 35) ? "C" : "fail";
		System.out.println("grade : " + grade);

	}

}
