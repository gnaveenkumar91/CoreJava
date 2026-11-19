package com.collectionsframework;
import java.util.Collection;
import java.util.ArrayList;
public class TestCollectionDemo1 {
	//arrays
	static Object[] arr= {100 , "srikanth"};
	

	public static void main(String[] args) {
		for(Object ob:arr) {
		System.out.print(ob+" ");
		}
		System.out.println();
		//we cannot create object for interfaces
		//Collection c=new  Collection()
		
		//Collection is a raw type. References to generic type Collection<E> should be parameterized
		Collection<Integer> c=new ArrayList<>();
		
		//c.add(null);
		c.add(100);
		c.add(200);
		c.add(300);
		
		//System.out.println(c);
		for(int i:c) {
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("*******************************");
        Collection<String> names=new ArrayList<String>();
        names.add("Nag");
        names.add("kalyan");
        names.add("venkat");
        System.out.println(names );
        
     
//        for(String s:names) {
//        	System.out.println(s);
//        }
        //Type safety: The method add(Object) belongs to the raw type Collection. References to generic type Collection<E> should be parameterized
        Collection c1=new ArrayList();
        c1.add("AmmaBanagaruThalli");
        c1.add(1);
        c1.add(true);
        c1.add(false);
        c1.add(1.9);
        c1.add(9.0);
        System.out.println(c1);
        
        for(Object a:c1) {
        	System.out.print(a+" , ");
        }
        
	}

}
