package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.EmailFriendPage;
import pages.HomePage;
import pages.ProductPage;
import utils.ExcelUtil;

import java.util.List;

public class EmailFriendTest extends TestBase {

    @Test
    public void emailFriend() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        // open product and email friend
        home.openProduct(products.get(0));
        ProductPage pp = new ProductPage(driver);
        pp.openEmailFriend(); // may or may not open a separate form

        EmailFriendPage ef = new EmailFriendPage(driver);
        ef.sendEmailToFriend("friend@example.com", "Check this product");
        Assert.assertTrue(ef.isEmailSent() || driver.getPageSource().contains("Only registered customers can use email a friend feature"), "Email friend not confirmed");
    }
}
