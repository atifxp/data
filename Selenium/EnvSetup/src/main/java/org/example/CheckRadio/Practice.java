package org.example.CheckRadio;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class Practice {
    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        WebElement element= driver.findElement(By.xpath("//input[@id='sunday']"));
        System.out.println(element.isSelected());
        element.click();
        System.out.println(element.isSelected());

        List<WebElement> checkbox= driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        System.out.println(checkbox.size());

        for(WebElement box:checkbox){
            if(!box.isSelected())
                box.click();
        }
        List<WebElement> genders= driver.findElements(By.xpath("//input[@type='radio' and @name='gender']"));
        System.out.println(genders.size());
        genders.get(0).click();
    }
}
