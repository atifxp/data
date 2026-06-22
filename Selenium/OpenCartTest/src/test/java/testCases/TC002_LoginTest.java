package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseTest{
    @Test
    public void verify_login(){
        try{
            HomePage hp= new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp= new LoginPage(driver);
            lp.setEmail(p.getProperty("email"));
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();

            MyAccountPage map= new MyAccountPage(driver);
            Assert.assertTrue(map.isMyAccountPageExist(),"Login Failed");
        } catch (Exception e) {
            Assert.fail();
        }
    }
}
