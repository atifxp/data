package org.example.pom.without;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;
    LoginPage(WebDriver driver){
        this.driver=driver;
    }
    By input_username_loc= By.xpath("//input[@placeholder='Username']");
    By input_password_loc= By.xpath("//input[@placeholder='Password']");
    By btn_login_loc = By.xpath("//button[normalize-space()='Login']");


    public void setUserName(String userName){
        driver.findElement(input_username_loc).sendKeys(userName);
    }

    public void setPassword(String password){
        driver.findElement(input_password_loc).sendKeys(password);
    }

    public void clickLogin(){
        driver.findElement(btn_login_loc).click();
    }
}
