package org.example.function;

import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<Integer> consumer1= (a)-> System.out.println("consume 1: "+ a);
        Consumer<Integer> consumer2= (a)-> System.out.println("consume 2: "+ a);
        consumer1.andThen(consumer2).accept(10);
    }
}
