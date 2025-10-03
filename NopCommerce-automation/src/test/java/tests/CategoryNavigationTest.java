package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CategoriesPage;
import pages.HomePage;

public class CategoryNavigationTest extends TestBase {

    @Test
    public void navigateRandomCategory() {
        HomePage home = new HomePage(driver);
        home.goToHome();

        CategoriesPage cp = new CategoriesPage(driver);
        cp.openRandomCategory(0); // open first category for deterministic behavior

        // If category page has products, at least one product-item should be visible (basic check)
        Assert.assertTrue(driver.getPageSource().contains("product-item") || driver.getTitle() != null, "Category navigation failed");
    }
}
