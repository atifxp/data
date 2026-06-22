package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseTest{
    @Test
    public void verify_account_registration(){
        HomePage hp= new HomePage(driver);
        hp.clickMyAccount();
        hp.clickRegister();

        AccountRegistrationPage arp= new AccountRegistrationPage(driver);
        arp.setFirstName("John");
        arp.setLastName("Jones");
        String email="Atifali"+((int)(Math.random()*10000) + "@mail.com");
        arp.setEmail(email);
        arp.setTelephone("8240971901");
        arp.setPassword("password123");
        arp.setConfirmPassword("password123");
        arp.setPrivacyPolicy();
        arp.clickContinue();

        String confirmationMessage= arp.getConfirmationMessage();
        Assert.assertEquals(confirmationMessage,"Your Account Has Been Created!");
    }
}


