package org.example.di;

public class Student {
    String name;
    Address address;

    public Student(String name, Address address) {
        this.name = name;
        this.address= address;
    }

    public void displayStudentInformation(){
        System.out.println("Student: " + name);
        address.showDetails();
    }
}
