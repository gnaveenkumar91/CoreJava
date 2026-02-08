//memory management...>method area and heap area
package com.javaintro;

public class Cricketer {
//declaration
//instance variables
	int jerseyno;
	String name;
//static variables
	static int countryid;
	static String countryname;

	public static void main(String[] args) {
		System.out.println("welcome to main main method");
		// create an object class
		
		System.out.println("*********object1 info");
		Cricketer c = new Cricketer();
		// Assigning the values
		countryid = 91;
		countryname = "india";
		c.jerseyno = 7;
		c.name = "dhoni";

		// accessing the static data directly is possible
		System.out.println("countryIdn : " + countryid);
		System.out.println("countryName : " + countryname);
		// accessing instance data
		// instance data we cannot access directly
		// if we want to access instance data,we must create an object
		System.out.println("jerseyno : " + c.jerseyno);
		System.out.println("jerseyname : " + c.name);
		
		System.out.println("*********object2 info");
		Cricketer v = new Cricketer();
		v.jerseyno = 18;
		v.name = "virat";

		System.out.println("countryIdn : " + countryid);// 91
		System.out.println("countryName : " + countryname);// india
		System.out.println("jerseyno : " + v.jerseyno);// 18
		System.out.println("jerseyname : " + v.name);// virat
		
		System.out.println("*********object3 info");
		Cricketer r = new Cricketer();
		countryid = 92;
		countryname = "bharath";
		r.jerseyno = 45;
		r.name = "rohith";

		System.out.println("countryIdn : " + countryid);// 92
		System.out.println("countryName : " + countryname);// bharath
		System.out.println("jerseyno : " + r.jerseyno);
		System.out.println("jerseyname : " + r.name);
		
		System.out.println("*********object4 info");
		Cricketer j = new Cricketer();
		j.jerseyno = 8;
		j.name = "jedaja";

		System.out.println("countryIdn : " + countryid);// 92
		System.out.println("countryName : " + countryname);// bharath
		System.out.println("jerseyno : " + j.jerseyno);// 8
		System.out.println("jerseyname : " + j.name);// jedaja
		
		System.out.println("*********object5 info");
		Cricketer h = new Cricketer();
		h.jerseyno = 43;
		h.name = "jedaja";

		System.out.println("countryIdn : " + countryid);// 92
		System.out.println("countryName : " + countryname);// bharath
		System.out.println("jerseyno : " + h.jerseyno);// 43
		System.out.println("jerseyname : " + h.name);// jedaja

		System.out.println("*********object6 info");
		Cricketer m = new Cricketer();

		System.out.println("countryIdn : " + countryid);// 92
		System.out.println("countryName : " + countryname);// bharath
		System.out.println("jerseyno : " + m.jerseyno);//0
		System.out.println("jerseyname : " + m.name);//null

	}

}
