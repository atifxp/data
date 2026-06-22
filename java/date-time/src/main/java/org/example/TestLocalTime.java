package org.example;

import java.time.Duration;
import java.time.LocalTime;

public class TestLocalTime {
    public static void main(String[] args) {
        LocalTime now= LocalTime.now();
        System.out.println("Time now: "+now);

        LocalTime breakTime= LocalTime.of(12,30);
        System.out.println("Break time: "+ breakTime);

        LocalTime parseTime= LocalTime.parse("10:30:00");
        System.out.println("parsed time: " + parseTime);

        LocalTime oneHourLater= now.plusHours(1);
        System.out.println("one hour later: "+ oneHourLater);

        System.out.println("Has break happened?: "+ now.isBefore(breakTime));

        Duration d= Duration.between(now,breakTime);
        System.out.println(d.toMinutes());
    }
}
