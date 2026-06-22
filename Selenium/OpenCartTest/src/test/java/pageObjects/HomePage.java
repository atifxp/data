package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement lnkMyAccounts;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement lnkRegister;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Login']")
    WebElement lnkLogin;

    public void clickMyAccount(){
        waitForClickability(this.lnkMyAccounts).click();
    }

    public void clickRegister(){
        waitForClickability(this.lnkRegister).click();
    }

    public void clickLogin(){
        waitForClickability(this.lnkLogin).click();
    }
}
