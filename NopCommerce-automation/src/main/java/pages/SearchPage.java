package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage {
    By results = By.cssSelector("div.product-item");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasResults() {
        return isDisplayed(results);
    }
}
