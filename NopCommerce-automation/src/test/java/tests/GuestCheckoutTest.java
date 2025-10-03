package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.HomePage;
import pages.ProductPage;
import utils.ExcelUtil;

import java.util.List;

public class GuestCheckoutTest extends TestBase {

    @Test
    public void checkoutAsGuest() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        home.openProduct(products.get(0));
        ProductPage pp = new ProductPage(driver);
        pp.addToCart();
        Thread.sleep(1500);

        CheckoutPage co = new CheckoutPage(driver);
        co.startCheckout();
        co.completeGuestCheckoutIfPresent();

        Assert.assertTrue(co.isOrderCompleted(), "Guest checkout failed");
    }
}
