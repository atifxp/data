package org.example.function;

import java.util.function.Function;

public class FunctionChaining {
    public static void main(String[] args) {
        Function<Integer, Integer> square= (x)-> x * x;
        Function<Integer, Integer> twice = x->x *2;
        Function<Integer,Integer> squareAndTwice= square.andThen(twice);
        System.out.println(squareAndTwice.apply(10));


    }
}
