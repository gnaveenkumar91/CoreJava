package com.collectionsframework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public class TestCollectionDemo2 {

	public static void main(String[] args) {
		Collection<String> boys=new ArrayList<>();
		boys.add("jay");
		boys.add("sai");
		boys.add("kalyan");
		boys.add("naveen");
		boys.add("kalyan");
		boys.add("kalyan");
		//boys.clear();
		System.out.println(boys);
		
		System.out.println(boys.contains("kalyan"));
        
		Collection<String> girls=new ArrayList();
        girls.add("Nisha");
        girls.add("Srija");
        girls.add("Nisha");
        girls.add("mahi");
        girls.add("Nithya");
        System.out.println(girls);
        
        
        Collection<String> students=new ArrayList();
        students.addAll(boys);
        students.addAll(girls);
        System.out.println(students);
        
        System.out.println("**********************");
        //boys.clear();//[]
        //boys.add("srikanth");
        //Returns true if this collection contains all of the elements in the specified collection.
        System.out.println(students.containsAll(boys));
        for(String student:students) {
        	System.out.println(student);
        }
        System.out.println("*******************");
        System.out.println(students);
        
        students.removeAll(boys);
        System.out.println(students);
        
        System.out.println(students.size());
        
        String st=new String("naveen");
        System.out.println(st.length());
        
        //collection to array
        Object[] arr=students.toArray();
        System.out.println(arr.length);
        for(Object o:arr) {
        	System.out.println(o);
        }
        
        //array to collection
        String[] s= {"naveen","raju"};
        Collection<String> c=Arrays.asList(s);;
        System.out.println(c);
	}

}
