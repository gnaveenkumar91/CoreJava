package com.logicalstatements1;

import java.util.Scanner;

public class TestNestedSwitchCaseDemo11 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter category");
		String catg = sc.next();
		switch (catg) {
		case "fru" -> {
			System.out.println("enter fruit name : ");
			String item = sc.next();
			switch (item) {
			case "bnn" -> System.out.println("Banana the cost is " + 100 + "rs");
			case "orn" -> System.out.println("orange the cost is " + 200 + "rs");
			case "mng" -> System.out.println("mango the cost is " + 300 + "rs");
			case "apl" -> System.out.println("aple the cost is " + 400 + "rs");
			default -> System.out.println("item is out stock !");

			}
		}
		case "veg" -> {
			System.out.println("enter vegetable name : ");
			String item = sc.next();
			switch (item) {
			case "tmt" -> System.out.println("Tomato " + 40 + "rs");
			case "ptt" -> System.out.println("pomato " + 60 + "rs");
			case "bnd" -> System.out.println("bendi " + 50 + "rs");
			case "drm" -> System.out.println("drumstics" + 30 + "rs");
			default -> System.out.println("out of stuck");
			}

		}

		default -> System.out.println("impossible situation");
		}

	}

}
