package org.example.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkLocator {
    public static void main(String[] args) {
        partialLinkText();
    }
    public static void linkText(){
        WebDriver driver= new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/challenging_dom");
        WebElement element=driver.findElement(By.linkText("foo"));
        element.click();
        System.out.println(element.getText());

    }
    public static void partialLinkText(){
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        driver.findElement(By.partialLinkText("Reg")).click();
    }

}
