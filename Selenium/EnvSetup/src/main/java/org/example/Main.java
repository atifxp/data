package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        WebDriver driver= new EdgeDriver();
        driver.get("https://orangehrm.com");
        String title= driver.getTitle();
        if(title.equals("OrangeHRM: All in One HR Software for Businesses")){
            System.out.println("Test Passed");
        } else{
            System.out.println("Test Failed");
        }
        driver.findElement(By.tag)
    }
}