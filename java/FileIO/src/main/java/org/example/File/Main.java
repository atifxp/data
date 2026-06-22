package org.example.File;

import java.io.File;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        showOnlyFiles();
    }
    public static void showFilesAndCount(){
        File f= new File("C:\\test");
        System.out.println(f.exists());
        int count=0;
        for(String file: f.list()){
            System.out.println(file);
            count++;
        }
        System.out.printf("Total %d files found",count);
    }

    public static void showOnlyFiles(){
        File f = new File("C:\\test");
        String[] files= f.list();
        int count=0;
        for(String file:files){
            File fileObj= new File(f,file);
            if(fileObj.isFile()){
                count++;
                System.out.println(file);
            }
        }
        System.out.printf("Total %d files found",count);
    }
}
