package com.mutithreading;

public class VirtualThreadDemo {

    public static void main(String[] args) {

        for(int i=1;i<=10;i++) {

        Thread.startVirtualThread(() -> {

     

            System.out.println(
                    "Hello from "
                    + Thread.currentThread());

        });
        } 
    }

}
