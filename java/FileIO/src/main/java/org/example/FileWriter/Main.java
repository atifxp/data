package org.example.FileWriter;

import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        test();
    }

    public static void test() throws IOException {
        FileWriter fw= new FileWriter("C:\\test/test.txt",false);
        fw.write(100);
        fw.write('a');
        fw.write("\nHello Word\nThis is PrintWriter printing stuff");
        fw.write(new char[]{'a','b','c'});
        fw.close();
    }
}
