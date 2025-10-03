package com.pluralsight;

public class ForLoop {
    public static void main(String[] args) throws InterruptedException {
        for (int i = 10; i >= 1; i--) {  // countdown from 10 to 1
            System.out.println(i);
            Thread.sleep(1000);  // pause for 1 second
        }
        System.out.println("Launch!");
    }
}