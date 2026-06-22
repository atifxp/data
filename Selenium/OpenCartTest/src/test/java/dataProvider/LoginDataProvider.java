package dataProvider;

import org.testng.annotations.DataProvider;
import utilities.ExcelUtil;

public class LoginDataProvider {
    @DataProvider(name = "LoginData")
    public Object[][] getLoginData(){
        return ExcelUtil.getSheetData("login_data");
    }
}
