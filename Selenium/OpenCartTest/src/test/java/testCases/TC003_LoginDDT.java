package testCases;

import dataProvider.LoginDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC003_LoginDDT extends BaseTest{

    @Test(
            dataProvider = "LoginData",
            dataProviderClass = LoginDataProvider.class
    )
    public void verify_loginDDT(String email, String password, String expectedRes){
       try{
           HomePage hp= new HomePage(driver);
           hp.clickMyAccount();
           hp.clickLogin();

           LoginPage lp= new LoginPage(driver);
           lp.setEmail(email);
           lp.setPassword(password);
           lp.clickLogin();

           MyAccountPage map= new MyAccountPage(driver);
           boolean targetPage= map.isMyAccountPageExist();

           if(expectedRes.equalsIgnoreCase("valid")){
               if(targetPage){
                   map.clickLogOut();
                   Assert.assertTrue(true);
               } else{
                   Assert.fail();
               }
           }
           else if(expectedRes.equalsIgnoreCase("invalid")){
               if(targetPage){
                   map.clickLogOut();
                   Assert.fail();
               } else{
                   Assert.assertTrue(true);
               }
           }
       } catch (Exception e) {
           Assert.fail();
       }

    }
}
