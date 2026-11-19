package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class Test1 {

	public static void main(String[] args) {
       Collection<Integer>n1=new ArrayList<Integer>();
       //n1.add(null);
       n1.add(90);
       n1.add(80);
       n1.add(40);
       System.out.println(n1);
       for(int n:n1) {
    	   System.out.println(n);
       }
       Collection<Integer>n2=new ArrayList<>();
       n2.add(45);
       n2.add(89);
       System.out.println(n2);
       
       System.out.println("********************");
        System.out.println(n2.addAll(n1));
        System.out.println(n2);
        n2.clear();
        System.out.println(n2);
      
       }
	

}
