package org.example.Select;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        WebElement countrySelect= driver.findElement(By.id("country"));
        Select drpCountry= new Select(countrySelect);

        drpCountry.selectByVisibleText("India");
        Thread.sleep(2000);
        drpCountry.selectByIndex(0);
        Thread.sleep(2000);
        drpCountry.selectByValue("germany");

        List<WebElement> options=drpCountry.getOptions();
        for(WebElement option:options){
            if(option.getText().equals("Japan")) option.click();
        }
    }
}
