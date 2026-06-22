package org.example.navigation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationExample {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(1000);
        driver.navigate().to("https://example.com/");
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(1000);
        driver.navigate().back();
        System.out.println(driver.getCurrentUrl());
        Thread.sleep(1000);
        driver.navigate().forward();
        System.out.println(driver.getCurrentUrl());
    }
}
