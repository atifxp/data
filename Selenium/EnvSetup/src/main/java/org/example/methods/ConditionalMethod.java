package org.example.methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ConditionalMethod {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/login");
        driver.manage().window().maximize();

        WebElement image= driver.findElement(By.xpath("//img[starts-with(@alt,'nopCommerce')]"));
        System.out.println(image.isDisplayed());

        WebElement emailBox= driver.findElement(By.id("Email"));
        System.out.println(emailBox.isEnabled());
    }
}
