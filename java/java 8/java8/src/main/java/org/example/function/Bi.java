package org.example.function;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class Bi {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> sum = (a, b) -> a + b;
        BiPredicate<Integer, Integer> isGreaterThan5 = (a, b) -> a + b > 5;
        BiConsumer<Integer, Integer> consume = (a, b) -> System.out.println("consume " + a + "," + b);
        // No BiSupplier as it takes no input
        System.out.println(sum.apply(4, 5));
        System.out.println(isGreaterThan5.test(1, 2));
        consume.accept(5,10);
    }
}
