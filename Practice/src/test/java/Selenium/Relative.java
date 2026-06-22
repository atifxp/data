package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.support.locators.RelativeLocator;

public class Relative {
    public void relative(){
        By above= RelativeLocator.with(By.id("name")).above(By.id("country"));
        By below= RelativeLocator.with(By.id("name")).below(By.id("country"));
        By left= RelativeLocator.with(By.id("name")).toLeftOf(By.id("country"));
        By right= RelativeLocator.with(By.id("name")).toRightOf(By.id("name"));

        // arguments[0].scrollIntoView(true)
    }
}
