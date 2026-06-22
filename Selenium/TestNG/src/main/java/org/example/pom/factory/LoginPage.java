package org.example.pom.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.log.Log;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement input_username;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement input_password;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement button_login;

    public void setUserName(String userName){
        input_username.sendKeys(userName);
    }

    public void setPassword(String password){
        input_password.sendKeys(password);
    }

    public void clickLogin(){
        button_login.click();
    }
}
