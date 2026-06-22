package Selenium;

import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Set;

public class switchTabs {
    WebDriver driver;
    public void handleTabs(){
        Set<String> windowHandles=  driver.getWindowHandles();
        for(String handle:windowHandles){
            driver.switchTo().window(handle);
        }
    }
}
