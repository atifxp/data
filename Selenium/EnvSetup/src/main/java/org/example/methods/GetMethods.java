package org.example.methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class GetMethods {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();

        System.out.println("+++++++++++++ GET METHODS +++++++++++++++++++++++");
        driver.get("https://opensource-demo.orangehrmlive.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        WebElement element= driver.findElement(By.linkText("OrangeHRM, Inc"));
        element.click();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
//        System.out.println(driver.getPageSource());
        System.out.println(driver.getWindowHandle());
        Set<String> windowIds=driver.getWindowHandles();
        System.out.println(windowIds);


        System.out.println("+++++++++++++ Conditional METHODS +++++++++++++++++++++++");
        System.out.println();
    }
}
