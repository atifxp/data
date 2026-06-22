package Selenium;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenShot {
    WebDriver driver;
    public void takeScreenShot() throws IOException {
        TakesScreenshot screenshot= (TakesScreenshot) driver;
        File src= screenshot.getScreenshotAs(OutputType.FILE);
        File dest= new File("/screenshots");
        FileUtils.copyFile(src,dest);
    }
}
