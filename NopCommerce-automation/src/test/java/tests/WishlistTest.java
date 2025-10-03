package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductPage;
import pages.WishlistPage;
import utils.ExcelUtil;

import java.util.List;

public class WishlistTest extends TestBase {

    @Test
    public void addToWishlist() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        home.openProduct(products.get(0));
        ProductPage pp = new ProductPage(driver);
        pp.addToWishlist();
        WishlistPage wp = new WishlistPage(driver);
        wp.addCurrentProductToWishlist(); // click add button on product page
        Thread.sleep(2000);
        wp.openWishlist();
        Assert.assertTrue(wp.isProductInWishlist(), "Wishlist is empty");
    }
}
