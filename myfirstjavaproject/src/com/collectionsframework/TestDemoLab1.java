package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestDemoLab1 {

	public static void main(String[] args) {
		List<Integer> n = new ArrayList();
		// Input: [4,3,2,7,8,2,3,1]
		n.add(4);
		n.add(3);
		n.add(2);
		n.add(7);
		n.add(8);
		n.add(2);
		n.add(3);
		n.add(1);
		
		List<Integer> repeat = new ArrayList();    

		for (int i = 0; i < n.size(); i++) {
			int count=0;
			for (int j = i + 1; j < n.size(); j++) {
				if (n.get(i).equals(n.get(j))) {
                   count++;
				}

			}
			if(count>0 && !repeat.contains(n.get(i))) {
				repeat.add(n.get(i));
			}
		}
		
		System.out.println(repeat);

	}

}
