package org.example.wait;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;
import java.util.function.Function;

public class FluentWaitExample {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();

        Wait<WebDriver> wait= new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(2))
                .ignoring(NoSuchElementException.class);

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        WebElement usernameInput= wait.until(new Function<WebDriver, WebElement>() {
            @Override
            public WebElement apply(WebDriver driver1){
                return driver1.findElement(By.xpath("//input[@name='username']"));
            }
        });
        usernameInput.sendKeys("Admin");

        WebElement passwordInput= wait.until((driver1)->driver1.findElement(By.xpath("//input[@type='password']")));
        passwordInput.sendKeys("admin123");

        WebElement submitButton= wait.until((driver1)->driver.findElement(By.xpath("//button[@type='submit']")));
        submitButton.click();
    }
}
