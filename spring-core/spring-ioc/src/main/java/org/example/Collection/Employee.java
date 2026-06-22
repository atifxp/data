package org.example.Collection;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee {
    List<Integer> entry;
    Set<String> address;
    Map<String,String> courses;


    public void setEntry(List<Integer> entry) {
        this.entry = entry;
    }

    public void setAddress(Set<String> address) {
        this.address = address;
    }

    public void setCourses(Map<String, String> courses) {
        this.courses = courses;
    }

    public void display(){
        System.out.println(entry);
        System.out.println(address);
        System.out.println(courses);
    }


}
