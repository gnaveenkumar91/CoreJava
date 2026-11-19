package com.collectionsframework;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListMethodsDemo {

    public static void main(String[] args) {

        System.out.println("========== CREATE LIST ==========");
        List<String> list = new ArrayList<>();


        // ---------------------------------------------------
        // add(E e)
        // Purpose : Adds element at end
        // Return  : boolean
        // ---------------------------------------------------
        System.out.println("\n1. add(E e)");
        list.add("Java");
        list.add("Spring");
        list.add("React");
        list.add("Angular");
        System.out.println(list);


        // ---------------------------------------------------
        // add(index, element)
        // Purpose : Insert element at specific index
        // Return  : void
        // ---------------------------------------------------
        System.out.println("\n2. add(index, element)");
        list.add(1, "Python");
        System.out.println(list);


        // ---------------------------------------------------
        // get(index)
        // Purpose : Gets element at index
        // Return  : Element
        // ---------------------------------------------------
        System.out.println("\n3. get(index)");
        System.out.println(list.get(2));


        // ---------------------------------------------------
        // set(index, element)
        // Purpose : Replaces existing element
        // Return  : old element
        // ---------------------------------------------------
        System.out.println("\n4. set(index, element)");
        System.out.println("Old Value : " + list.set(2, "Hibernate"));
        System.out.println(list);


        // ---------------------------------------------------
        // remove(index)
        // Purpose : Removes element using index
        // Return  : removed element
        // ---------------------------------------------------
        System.out.println("\n5. remove(index)");
        System.out.println("Removed : " + list.remove(3));
        System.out.println(list);


        // ---------------------------------------------------
        // remove(object)
        // Purpose : Removes specific object
        // Return  : boolean
        // ---------------------------------------------------
        System.out.println("\n6. remove(object)");
        System.out.println(list.remove("Angular"));
        System.out.println(list);


        // ---------------------------------------------------
        // size()
        // Purpose : Total elements count
        // Return  : int
        // ---------------------------------------------------
        System.out.println("\n7. size()");
        System.out.println(list.size());


        // ---------------------------------------------------
        // contains(object)
        // Purpose : Checks element exists or not
        // Return  : boolean
        // ---------------------------------------------------
        System.out.println("\n8. contains(object)");
        System.out.println(list.contains("Java"));
        System.out.println(list.contains("NodeJS"));


        // ---------------------------------------------------
        // indexOf(object)
        // Purpose : First occurrence index
        // Return  : int
        // ---------------------------------------------------
        System.out.println("\n9. indexOf(object)");
        list.add("Java");
        System.out.println(list);
        System.out.println(list.indexOf("Java"));


        // ---------------------------------------------------
        // lastIndexOf(object)
        // Purpose : Last occurrence index
        // Return  : int
        // ---------------------------------------------------
        System.out.println("\n10. lastIndexOf(object)");
        System.out.println(list.lastIndexOf("Java"));


        // ---------------------------------------------------
        // isEmpty()
        // Purpose : Checks list empty or not
        // Return  : boolean
        // ---------------------------------------------------
        System.out.println("\n11. isEmpty()");
        System.out.println(list.isEmpty());


        // ---------------------------------------------------
        // subList(from,to)
        // Purpose : Creates sub list
        // Return  : List
        // ---------------------------------------------------
        System.out.println("\n12. subList(from,to)");
        System.out.println(list.subList(0, 2));


        // ---------------------------------------------------
        // iterator()
        // Purpose : Forward traversal
        // Return  : Iterator
        // ---------------------------------------------------
        System.out.println("\n13. iterator()");
        Iterator<String> itr = list.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }


        // ---------------------------------------------------
        // listIterator()
        // Purpose : Forward + Backward traversal
        // Return  : ListIterator
        // ---------------------------------------------------
        System.out.println("\n14. listIterator()");
        ListIterator<String> litr = list.listIterator();

        System.out.println("Forward Direction");
        while (litr.hasNext()) {
            System.out.println(litr.next());
        }

        System.out.println("Backward Direction");
        while (litr.hasPrevious()) {
            System.out.println(litr.previous());
        }


        // ---------------------------------------------------
        // clear()
        // Purpose : Removes all elements
        // Return  : void
        // ---------------------------------------------------
        System.out.println("\n15. clear()");
        list.clear();
        System.out.println(list);


        // ---------------------------------------------------
        // isEmpty() after clear
        // ---------------------------------------------------
        System.out.println("\n16. isEmpty() after clear");
        System.out.println(list.isEmpty());
    }
}