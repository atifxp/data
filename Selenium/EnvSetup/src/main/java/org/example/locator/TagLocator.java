package org.example.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TagLocator {
    public static void main(String [] args){
        WebDriver driver= new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/challenging_dom");
        List<WebElement> list= driver.findElements(By.tagName("a"));
        System.out.printf("There are %d links",list.size());
    }
}
