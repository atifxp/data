package org.example.BufferedReader;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br= new BufferedReader(new FileReader("C:\\test\\test.txt"));
        String line= br.readLine();
        while(line!=null){
            System.out.println(line);
            line=br.readLine();
        }
    }
}
