package org.example;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Format {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String data= formatter.format(LocalDateTime.now());

        LocalDateTime parse= LocalDateTime.parse(data,formatter);
        System.out.println(parse);
    }
}
