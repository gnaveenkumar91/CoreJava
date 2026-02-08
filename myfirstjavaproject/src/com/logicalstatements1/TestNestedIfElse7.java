package com.logicalstatements1;

import java.util.Scanner;

public class TestNestedIfElse7 {

	public static void main(String[] args) {
		System.out.println("matrimonial app");
		Scanner sc=new Scanner(System.in);
		
		System.out.println("can u enter ur name");
		String name=sc.nextLine();
		
		System.out.println("Can you please enter assets& salary info");
		double assetsInfo=sc.nextDouble();
		System.out.println("eneter salary");
		double salary=sc.nextDouble();
		
		if(assetsInfo >= 5000000.00 || salary>=250000.00) {
			System.out.println("we can proceed further : " + name);
			System.out.println("enter ur age : ");
			int age=sc.nextInt();
			if(age>26 && age <=28) {
				System.out.println("okay then enter weight and height");
				
				System.out.println("enter you weight : ");
				double weight=sc.nextDouble();
				
				System.out.println("enter ur height : ");
				double height =sc.nextDouble();
				if((weight >65 && weight <=70) && (height >=5.3 && height <=6.2)) {
					System.out.println("procced further we need more info :");
					
					System.out.println("Do u have siblings..?  If yes enter true or false  ");
					
					boolean sibStutas =sc.nextBoolean();
					if(!sibStutas) {
						System.out.println("ur profile almost matched ");
					}else {
						System.out.println("sorry for the inconvience");
					}
				}else {
					System.out.println("you must need to join zym");
				}
			}else {
				System.out.println("ur age not matching");
			}
			
		}else {
			System.out.println("you can leave!!");
		}

	}

}
