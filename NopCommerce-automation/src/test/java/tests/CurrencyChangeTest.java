package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CurrencyPage;
import pages.HomePage;

public class CurrencyChangeTest extends TestBase {

    @Test
    public void changeCurrency() {
        HomePage home = new HomePage(driver);
        home.goToHome();

        CurrencyPage cp = new CurrencyPage(driver);
        String before = cp.getFirstProductPriceText();

        // Change currency
        cp.setCurrency("Euro");

        // Explicit wait until price text changes
        String after = "";
        int retries = 5;
        while (retries-- > 0) {
            after = cp.getFirstProductPriceText();
            if (!after.equals(before)) break;
            cp.waitForSeconds(1000); // still fallback
        }

        Assert.assertNotEquals(before, after, "Currency did not change");
    }
}

