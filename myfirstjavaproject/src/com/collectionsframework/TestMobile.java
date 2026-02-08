package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		Mobile m1  = new Mobile("9R",   "OnePlus",   40000.00, "Blue");
		Mobile m2  = new Mobile("Nord", "OnePlus",   32000.00, "Black");
		Mobile m3  = new Mobile("S23",  "Samsung",   75000.00, "Green");
		Mobile m4  = new Mobile("iPhone 14", "Apple", 72000.00, "White");
		Mobile m5  = new Mobile("iPhone 15", "Apple", 82000.00, "Black");
		Mobile m6  = new Mobile("Pixel 8", "Google", 68000.00, "Grey");
		Mobile m7  = new Mobile("Redmi Note 13", "Xiaomi", 18000.00, "Blue");
		Mobile m8  = new Mobile("Realme 12 Pro", "Realme", 23000.00, "Gold");
		Mobile m9  = new Mobile("V30", "Vivo", 29000.00, "Purple");
		Mobile m10 = new Mobile("Edge 40", "Motorola", 26000.00, "Green");
        List<Mobile> mobileList=new ArrayList<>();
        mobileList.add(m1);
        mobileList.add(m2);
        mobileList.add(m3);
        mobileList.add(m4);
        mobileList.add(m5);
        mobileList.add(m6);
        mobileList.add(m7);
        mobileList.add(m8);
        mobileList.add(m9);
        mobileList.add(m10);
        
        Comparator<Mobile> c=new Comparator<Mobile>() {

			@Override
			public int compare(Mobile o1, Mobile o2) {
				if(o1.price<o2.price) {
					return -1;
				}else if(o1.price>o2.price) {
					return 1;
				}else {
				return 0;
				}
			}
        	
        };
        
        Collections.sort( mobileList, c);
        
       for(Mobile m:mobileList) {
    	   System.out.println(m);
       }
	}

}
