package Selenium.action;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class KeyboardHandle {
    WebDriver driver;
    WebElement element;
    public void keyboard(){
        Actions actions= new Actions(driver);
        // Send keys
        actions.sendKeys("Hello");
        actions.sendKeys(element,"Hello");

        // Keys up and down
        actions.keyDown(Keys.CONTROL)
                .sendKeys("C")
                .sendKeys("V")
                .keyUp(Keys.CONTROL);

        // Scroll
        actions.scrollToElement(element);
        actions.scrollByAmount(10,10);

        // Pause in action
        actions.pause(Duration.ofSeconds(10));


        Actions actions1= new Actions(driver);
        Action actionBuild= actions1.keyDown(Keys.CONTROL).sendKeys("A").build();
        actionBuild.perform();
    }
}
