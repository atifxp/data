package org.example;

import java.time.LocalDate;
import java.util.Scanner;

public class TestLocalDate {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        // 1.
        LocalDate today= LocalDate.now();
        System.out.println("Today: "+today.toString());

        // 2.
        LocalDate independence= LocalDate.of(1947, 8, 15);
        System.out.println("Independence Day: "+independence);

        // 3.
        System.out.println("Enter a date");
        String iDate= sc.nextLine();
        LocalDate parsedDate= LocalDate.parse(iDate);
        System.out.println("Custom date"+ parsedDate);

        // 4.
        System.out.println("day: "+ today.getDayOfMonth() + " month: " + today.getMonth() + " year: "+ today.getYear());

        LocalDate tomorrow= today.plusDays(1);
        LocalDate lastWeek= today.minusWeeks(1);
        LocalDate nextYear= today.plusYears(1);
        System.out.println("Tomorrow: "+ tomorrow);
        System.out.println("Last Week: "+ lastWeek);
        System.out.println("Next Year: "+ nextYear);

        // 5.
        System.out.println("Is independence past: " + today.isAfter(independence));
    }
}
