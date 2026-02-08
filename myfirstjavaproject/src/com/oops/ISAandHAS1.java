package com.oops;
class Animal {                      // Parent class
    void eat() {
        System.out.println("Animal is eating");
    }
}

// IS-A relationship: Dog IS-A Animal
class Dog extends Animal {          
    Tail tail = new Tail();         // HAS-A relationship: Dog HAS-A Tail

    void bark() {
        System.out.println("Dog is barking");
    }
}

class Tail {                        // Part of Dog
    void wag() {
        System.out.println("Tail is wagging");
    }
}

public class ISAandHAS1{
    public static void main(String[] args) {

        Dog d = new Dog();

        // IS-A (Dog is an Animal)
        d.eat();   // inherited from Animal
        d.bark();  // Dog method

        // HAS-A (Dog has a Tail)
        d.tail.wag();
    }
}

