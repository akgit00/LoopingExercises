package com.pluralsight;

public class DoWhileLoop {
    public static void main(String[] args) {
        int count = 0;  // start counter at 0

        do {
            System.out.println("I love Java");
            count++;  // increase count by 1 each time
        } while (count < 5);  // condition is checked AFTER the loop body
    }
}