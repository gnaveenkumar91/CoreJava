package com.oops;

class Encapsulation {
    private String name;
    private int age;

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }

    // Setter with validation
    public void setAge(int age) {
        if (age > 0 && age < 120) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    // Getter
    public int getAge() {
        return age;
    }

    // ⭐ You can write any other method here
    public void displayDetails() {
        System.out.println("Name: " + name + ", Age: " + age);
    }


}
