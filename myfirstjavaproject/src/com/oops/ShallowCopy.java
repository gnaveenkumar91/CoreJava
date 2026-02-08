/*
 * package com.oops;
 * 
 * class Address { String city = "hyd"; }
 * 
 * class Student implements Cloneable { // ✅ Implement Cloneable interface
 * String name = "xyz"; int rollno = 123; Address add = new Address();
 * 
 * // ✅ Override clone() method protected Object clone() throws
 * CloneNotSupportedException { return super.clone(); // calls Object class
 * clone() } }
 * 
 * public class ShallowCopy { public static void main(String[] args) throws
 * CloneNotSupportedException { System.out.println("main method started");
 * 
 * Student s1 = new Student(); Student s2 = (Student) s1.clone(); // ✅ cast the
 * cloned object
 * 
 * // Print original object details System.out.println("s1: " + s1.name + ", " +
 * s1.rollno + ", " + s1.add.city); System.out.println("s2: " + s2.name + ", " +
 * s2.rollno + ", " + s2.add.city);
 * 
 * // Change city in s2’s address s2.add.city = "Chennai";
 * 
 * // Print again to show shallow copy effect
 * System.out.println("\nAfter changing city in s2:");
 * System.out.println("s1 city: " + s1.add.city); System.out.println("s2 city: "
 * + s2.add.city); } }
 */