package com.collectionsframework;

import java.util.*;

public class CursorDemo {

    public static void main(String[] args) {

        /***********************
         * 1. ENUMERATION (Vector)
         ***********************/
        System.out.println("---- Enumeration ----");

        Vector<Integer> vector = new Vector<>();
        vector.add(10);
        vector.add(20);
        vector.add(30);

        Enumeration<Integer> en = vector.elements();

        while (en.hasMoreElements()) {
            System.out.println(en.nextElement());
           
        }
        


        /***********************
         * 2. ITERATOR (ArrayList)
         ***********************/
        System.out.println("\n---- Iterator ----");

        List<Integer> list1 = new ArrayList<>();
        list1.add(100);
        list1.add(200);
        list1.add(300);

        Iterator<Integer> it = list1.iterator();

        while (it.hasNext()) {
            Integer val = it.next();

            // safe removal example
            if (val == 200) {
                it.remove();
            }

            System.out.println(val);
        }

        System.out.println("After Iterator remove: " + list1);


        /***********************
         * 3. LISTITERATOR (ArrayList)
         ***********************/
        System.out.println("\n---- ListIterator ----");

        List<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);

        ListIterator<Integer> li = list2.listIterator();

        // forward traversal + modify
        while (li.hasNext()) {
            Integer val = li.next();

            if (val == 2) {
                li.set(200);   // modify
            }

            System.out.println("Forward: " + val);
        }

        // backward traversal
        while (li.hasPrevious()) {
            System.out.println("Backward: " + li.previous());
        }

        System.out.println("After ListIterator modify: " + list2);
    }
}