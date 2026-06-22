package org.example.di;

public class Address {
    String address;
    public void setAddress(String address){
        this.address= address;
    }
    public void showDetails(){
        System.out.println("Address: "+ address);
    }
}
