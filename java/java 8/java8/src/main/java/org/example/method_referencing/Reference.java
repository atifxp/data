package org.example.method_referencing;

import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Reference {
    public static void main(String[] args) {

        // 1. Static Method
        // Function<String, Integer> parser= (s)-> Integer.parseInt(s);
        Function<String, Integer> parser= Integer::parseInt;
        Integer num=parser.apply("123");
        System.out.println("Number: "+num);

        // 2. Instance method specific instance
        String prefix = "Hello World";
        // Predicate<String> startsWith= (s)-> prefix.startsWith(s);
        Predicate<String> startsWith = prefix::startsWith;
        boolean isTrue= startsWith.test("He");
        System.out.println("Starts with: " + isTrue);

        // 3. Instance of arbitary instance passed
        // Function<String, String> upperCase= (x)-> x.toUpperCase();
        Function<String,String> upperCase= String::toUpperCase;
        String newStr= upperCase.apply("atif");
        System.out.println(newStr);

        // 4. constructor referencing
        Supplier<ArrayList<Integer>> creator= ArrayList::new;
        ArrayList<Integer> list= creator.get();
        list.add(10);
        list.add(20);
        System.out.println(list);
    }
}
