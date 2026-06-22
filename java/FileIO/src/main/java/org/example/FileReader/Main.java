package org.example.FileReader;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        readViaArray();
    }
    public static void readOneByOne() throws IOException {
        FileReader fr= new FileReader("C:\\test/test.txt");
        int i=fr.read();
        while (i!=-1){
            System.out.print((char)i);
            i=fr.read();
        }
        fr.close();
    }

    public static void readViaArray() throws IOException {
        File f= new File("C:\\test/test.txt");
        char[] content= new char[(int)f.length()];
        FileReader fr= new FileReader(f);
        fr.read(content);
        for(char ch:content){
            System.out.print(ch);
        }
        fr.close();
    }
}
