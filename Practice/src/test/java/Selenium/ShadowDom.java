package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShadowDom {
    WebDriver driver;
    public void accessShadow(){
        WebElement shadowHost= driver.findElement(By.id("host"));
        SearchContext shadowRoot= shadowHost.getShadowRoot();

        shadowRoot.findElement(By.cssSelector(""));


    }
}
