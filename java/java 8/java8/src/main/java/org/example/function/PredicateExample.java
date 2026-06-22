package org.example.function;

import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {
        Predicate<Integer> checkEven= (x)-> x%2==0;
        Predicate<Integer> checkGreater5 = (x)-> x>5;

        Predicate<Integer> checkEvenAndGreater5= checkEven.and(checkGreater5);
        System.out.println("Check even: " + checkEven.test(5));
        System.out.println("Check greater than 5 " + checkGreater5.test(7));
        System.out.println("Check greater than 5 and even " + checkEvenAndGreater5.test(4));
    }
}
