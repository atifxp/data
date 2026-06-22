package Selenium.action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class CanvasInteraction {
    WebDriver driver;

    public void canvas(){
        WebElement canvas= driver.findElement(By.xpath(""));

        Actions actions= new Actions(driver);
        actions.moveToElement(canvas,-100,-100);
        actions.clickAndHold();
        actions.moveByOffset(10,10);
        actions.moveByOffset(210,10);
        actions.release();
        actions.perform();

    }
}
