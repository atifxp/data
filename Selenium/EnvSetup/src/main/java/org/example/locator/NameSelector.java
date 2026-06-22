package org.example.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class NameSelector {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement usernameField=driver.findElement(By.name("username"));

        WebElement passwordField=driver.findElement(By.name("password"));
        usernameField.sendKeys("Admin");
        passwordField.sendKeys("admin123");
        WebElement submitBtn= driver.findElement(By.tagName("button"));
        submitBtn.click();
    }
}
