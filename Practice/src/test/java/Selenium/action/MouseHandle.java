package Selenium.action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class MouseHandle {
    WebDriver driver;
    WebElement element;
    public void handle(){
        // click
        Actions actions= new Actions(driver);
        actions.click().doubleClick().contextClick();
        actions.click(element).doubleClick(element).contextClick(element);

        //  click and hold and relase
        actions.clickAndHold(element);
        actions.release();

        // Move to element
        actions.moveToElement(element);
        actions.moveByOffset(50,20);
        actions.moveToLocation(50,20);

        // Drag and drop
        WebElement src=driver.findElement(By.xpath(""));
        WebElement dest=driver.findElement(By.xpath(""));
        actions.dragAndDrop(src,dest);

        // Scroll
        actions.pause(Duration.ofSeconds(10));
        actions.scrollToElement(element);
        actions.scrollByAmount(10,10);


    }
}
