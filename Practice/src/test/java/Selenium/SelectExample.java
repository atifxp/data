package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectExample {
    WebDriver driver;
    public void selectHandler(){
        WebElement element= driver.findElement(By.xpath(""));
        Select select= new Select(element);
        select.selectByValue("india");
        select.selectByIndex(0);
        select.selectByVisibleText("India");
    }
}
