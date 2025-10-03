package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.ExcelUtil;

import java.util.List;

public class UserLoginTest extends TestBase {

    @Test
    public void userCanLogin() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();
        home.openLogin();

        LoginPage login = new LoginPage(driver);

        ExcelUtil ex = new ExcelUtil("testdata/users.xlsx");
        List<String[]> users = ex.getSheetData("Users");
        String[] user = users.get(0);

        login.login(user[2], user[3]);
        Assert.assertTrue(login.isLoggedIn(), "Login failed");
    }
}
