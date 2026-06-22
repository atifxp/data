package org.example.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdSelector {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/challenging_dom");
        WebElement element=driver.findElement(By.id("page-footer"));
        System.out.println(element.getText());
        System.out.println("Is element displayed: "+element.isDisplayed());
    }
}
