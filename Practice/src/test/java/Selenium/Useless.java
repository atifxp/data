package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Useless {
    WebDriver driver;
    public void setup(){
        driver.manage().window().maximize();
    }

    public void setAndClear(){
        WebElement input;
        input.clear();
        input.sendKeys("Hello");
        WebElement button;
        button.click();
    }
}
