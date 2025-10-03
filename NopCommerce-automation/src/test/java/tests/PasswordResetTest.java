package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.PasswordRecoveryPage;
import pages.HomePage;
import utils.ExcelUtil;

import java.util.List;

public class PasswordResetTest extends TestBase {

    @Test
    public void resetPassword() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();
        PasswordRecoveryPage pr = new PasswordRecoveryPage(driver);
        pr.openRecovery();

        ExcelUtil ex = new ExcelUtil("testdata/users.xlsx");
        List<String[]> users = ex.getSheetData("Users");
        String[] user = users.get(0);

        pr.recover(user[2]);
        Assert.assertTrue(pr.isRecoverySucceeded(), "Password recovery failed");
    }
}
