package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CompareProductsPage;
import utils.ExcelUtil;

import java.util.List;

public class CompareProductsTest extends TestBase {

    @Test
    public void addToCompare() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ExcelUtil ex = new ExcelUtil("testdata/products.xlsx");
        List<String> products = ex.getColumn("Products", 0);

        // open first product and add to compare
        home.openProduct(products.get(0));
        CompareProductsPage cp = new CompareProductsPage(driver);
        cp.addToCompare();
        Thread.sleep(1000);

        // open second product and add to compare
        home.openProduct(products.get(1));
        cp.addToCompare();
        Thread.sleep(1000);

        cp.openCompare();
        Assert.assertTrue(cp.hasComparedProducts(), "No compared products found");
    }
}
