package org.example.BufferedWriter;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        FileWriter fw=new FileWriter("text.txt",true);
        BufferedWriter bw=new BufferedWriter(fw);
        bw.write("Hello");
        bw.newLine();
        bw.write("Lets see");
        bw.close(); // automatically internal filewriter is closed
        fw.close();
    }
}
