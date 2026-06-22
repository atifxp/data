package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Checkbox {
    WebDriver driver;
    public void main(String[] args) {
        WebElement element= driver.findElement(By.xpath(""));
        element.isSelected();
        element.click();
    }
}
