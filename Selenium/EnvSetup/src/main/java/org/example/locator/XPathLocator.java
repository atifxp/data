package org.example.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathLocator {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        driver.manage().window().maximize();
        WebElement element= driver.findElement(By.xpath("//input[@placeholder='Search store']"));
        System.out.println(element.isDisplayed());
        element.sendKeys("Iphone");
        driver.findElement(By.xpath("//button[@type='submit']")).click();


        // text()
        WebElement iphone= driver.findElement(By.xpath("//a[text()='Apple iPhone 16 128GB']"));
        System.out.println(iphone.getText());

        // Contains()
        WebElement price= driver.findElement(By.xpath("//span[contains(text(),'$')]"));
        WebElement wishlist= driver.findElement(By.xpath("//button[contains(@title,'wishlist')]"));

        System.out.println(price.getText()+" "+wishlist.getText());

        // start-wth
        WebElement category= driver.findElement(By.xpath("//span[starts-with(@class,'footer-d')]"));
        System.out.println(category.getText());
    }
}
