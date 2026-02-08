package com.collectionsframework;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestMapDemo2 {

	public static void main(String[] args) {
	Map<String,String> map=new HashMap<>();
	map.put("AP", "Andhra Pradesh");
	map.put("TG", "Telangana");
	map.put("KA", "Karnataka");
	map.put("TN", "Tamil Nadu");
	map.put("MH", "Maharashtra");
	map.put("UP", "Uttar Pradesh");
	map.put("RJ", "Rajasthan");
	map.put("GJ", "Gujarat");
	map.put("MP", "Madhya Pradesh");
	map.put("KL", "Kerala");
	map.put("DL", "Delhi");
	map.put("PB", "Punjab");
	map.put("HR", "Haryana");
	Set<Entry<String,String>> entries=map.entrySet();
	for(Entry<String,String> entry:entries) {
		System.out.println(entry.getKey()+"->"+entry.getValue() );
	}
	//System.out.println(map.entrySet());
	
    System.out.println("********************");
	System.out.println(map);
//     for(String m:map) {
//    	 
//     }
	
     System.out.println(map.containsKey("TN"));
     System.out.println(map.containsValue("Delhi"));
     System.out.println(map.get("PB"));
     System.out.println(map.isEmpty());
     System.out.println(map.keySet());//Set<K>
	 System.out.println(map.values());//Collection<V>
	}
	
	
	

}
