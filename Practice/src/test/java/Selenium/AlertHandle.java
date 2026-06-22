package Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertHandle {
    WebDriver driver;
    public void alertHandle(){
        Alert alert = driver.switchTo().alert();
        alert.getText();
        alert.accept();
        alert.dismiss();
        alert.sendKeys("Hello");
    }
}
