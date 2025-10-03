package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.RegisterPage;
import utils.ExcelUtil;

import java.util.List;

public class UserRegistrationTest extends TestBase {

    @Test
    public void userCanRegister() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();
        home.openRegister();

        RegisterPage reg = new RegisterPage(driver);

        // read data from testdata/users.xlsx sheet 'Users'
        ExcelUtil ex = new ExcelUtil("testdata/users.xlsx");
        List<String[]> users = ex.getSheetData("Users");

        // take first row as test user (firstname, lastname, email, password)
        String[] user = users.get(0);
        reg.register(user[0], user[1], user[2], user[3]);

        Assert.assertTrue(reg.isRegistrationSuccessful(), "Registration failed");
    }
}
