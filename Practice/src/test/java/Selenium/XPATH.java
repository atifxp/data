package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class XPATH {
    WebDriver driver;
    public void testXpath(){
        // / = direct child //=any decendant at any level
        // tagName[@attribute=""]
        // contains() start-with
        WebElement element= driver.findElement(By.xpath("//input[contains(@name,'school')]"));
        WebElement element2= driver.findElement(By.xpath("//div[text()='Hello']"));
        WebElement btn= driver.findElement(By.xpath("//div[starts-with(text(),'Click me')]"));
        WebElement btn2= driver.findElement(By.xpath("//div[starts-with(@id,'btn-')]"));
        WebElement div= driver.findElement(By.xpath("//div[normalize-space()='testing']"));
    }

    public void textAxes(){
        By parent= By.xpath("//input[@name='country']/parent::div");
        By ancestor= By.xpath("//input[@name='country']/ancestor::div");
        By followingSibling= By.xpath("//input[@name='country']/following-sibling::input");
        By precedingSibling= By.xpath("//input[@name='country']/preceding-sibling::input");


    }
}
