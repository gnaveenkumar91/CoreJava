package com.mutithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class MyTask implements Runnable {

    @Override
    public void run() {

        System.out.println(
                Thread.currentThread().getName()
                +" is executing task");

    }

}

public class ExecutorDemo {

    public static void main(String[] args) {

        ExecutorService service =
                Executors.newFixedThreadPool(3);//3 threa oplete the 10 tasks without reating new threads again and gain

        for(int i=1;i<=10;i++) {

            service.execute(new MyTask());

        }

        service.shutdown();

    }

}
