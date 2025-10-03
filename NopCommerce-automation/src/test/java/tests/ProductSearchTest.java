package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPage;

public class ProductSearchTest extends TestBase {

    @Test
    public void searchProduct() {
        HomePage home = new HomePage(driver);
        home.goToHome();
        home.search("computer");

        SearchPage sp = new SearchPage(driver);
        Assert.assertTrue(sp.hasResults(), "Search returned no results");
    }
}
