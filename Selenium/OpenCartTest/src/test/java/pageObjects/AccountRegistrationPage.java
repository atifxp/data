package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
    public AccountRegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstName;

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastName;

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPassword;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkdPolicy;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;


    public void setFirstName(String firstName){
        this.txtFirstName.sendKeys(firstName);
    }

    public void setLastName(String lastName){
        this.txtLastName.sendKeys(lastName);
    }

    public void setEmail(String email){
        this.txtEmail.sendKeys(email);
    }

    public void setTelephone(String telephone){
        this.txtTelephone.sendKeys(telephone);
    }
    public void setPassword(String password){
        this.txtPassword.sendKeys(password);
    }
    public void setConfirmPassword(String confirmPassword){
        this.txtConfirmPassword.sendKeys(confirmPassword);
    }

    public void setPrivacyPolicy(){
        this.chkdPolicy.click();
    }

    public void clickContinue(){
        waitForClickability(this.btnContinue).click();
    }

    public String getConfirmationMessage(){
        try{
            return msgConfirmation.getText();
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
