package com.labpractice;
public class TestDemo1 {
    // Static method
    static void staticMethod() {
        System.out.println("This is a static method");
     
    }

    // Instance method
    void instanceMethod() {
        System.out.println("This is an instance method");
    }

    // Static block executes before main()
    static {
        // Call static method directly
        staticMethod();

        // Create object here (not inside main)
        TestDemo1 c = new TestDemo1();
        c.instanceMethod();
    }

    public static void main(String[] args) {
        //System.out.println("Main method executed");
    }
}




