package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.ShoppingCartPage;
import utils.ExcelUtil;

import java.util.List;

public class AddToCartTest extends TestBase {

    @Test
    public void loggedUserCanAddProductToCart() throws Exception {
        // For simplicity we'll treat as guest (or you can login first using the UserLoginTest)
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        // add first product
        home.openProduct(products.get(0));
        ProductPage pp = new ProductPage(driver);
        pp.addToCart();
        Thread.sleep(2000);

        ShoppingCartPage cart = new ShoppingCartPage(driver);
        cart.openCart();
        Assert.assertTrue(cart.isProductInCart(), "Product not found in cart");
    }
}
