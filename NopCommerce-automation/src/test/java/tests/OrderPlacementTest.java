package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.ShoppingCartPage;
import pages.CheckoutPage;
import utils.ExcelUtil;

import java.util.List;

public class OrderPlacementTest extends TestBase {

    @Test
    public void createOrder() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        // Add product
        home.openProduct(products.get(0));
        ProductPage pp = new ProductPage(driver);
        pp.addToCart();
        Thread.sleep(1500);

        // Open cart and proceed to checkout
        ShoppingCartPage cart = new ShoppingCartPage(driver);
        cart.openCart();
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.startCheckout();
        checkout.completeGuestCheckoutIfPresent();

        Assert.assertTrue(checkout.isOrderCompleted(), "Order was not completed");
    }
}
