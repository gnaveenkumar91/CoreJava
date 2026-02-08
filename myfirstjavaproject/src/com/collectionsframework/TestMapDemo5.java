package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
//Note:HashMap is dominating Garbage Collection,where Garbage Collector dominating WeakHashMap.
class Temp{
	@Override
	public String toString() {

		return "Temp";
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}
}

public class TestMapDemo5 {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started");
		
		Temp s=new Temp();
		
		//Map<Object,String> m1=new HashMap<>();
		Map<Object,String> m1=new WeakHashMap<>();
		m1.put(s, "srikanth");
		System.out.println(m1);
		s= null;
		System.gc();
		Thread.sleep(5000);
		System.out.println(m1);

	}

}
