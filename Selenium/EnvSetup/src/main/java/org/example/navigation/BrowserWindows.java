package org.example.navigation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BrowserWindows {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        WebElement element= driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM, ')]"));
        element.click();

        Set<String> windowIdSet= driver.getWindowHandles();
        List<String> windowId= new ArrayList<>(windowIdSet);
        for(String wId: windowId){
            System.out.println(wId);
        }
        System.out.println(driver.getCurrentUrl());
        driver.switchTo().window(windowId.get(1));
        System.out.println(driver.getCurrentUrl());
    }
}
