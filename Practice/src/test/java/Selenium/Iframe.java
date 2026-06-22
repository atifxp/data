package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Iframe {
    WebDriver driver;
    public void testIframe() throws NoSuchFrameException {
        // Based on index
        driver.switchTo().frame(0);
        // Based on name/id
        driver.switchTo().frame("youtube_frame");
        // Based on WebElement
        WebElement iframe_element= driver.findElement(By.xpath(""));
        driver.switchTo().frame(iframe_element);

        // Interact

        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent() ;

//        driver.get() accepts only string while driver.navigate().to() accept url object aswell as string
    }
}
