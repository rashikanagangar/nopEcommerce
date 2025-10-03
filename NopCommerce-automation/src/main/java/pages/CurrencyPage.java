package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class CurrencyPage extends BasePage {
    By currencyDropdown = By.id("customerCurrency");
    By firstProductPrice = By.cssSelector(".prices");

    public CurrencyPage(WebDriver driver) {
        super(driver);
    }

    public void setCurrency(String currency) {
        Select select = new Select(el(currencyDropdown));
        select.selectByVisibleText(currency);  // Example: "Euro" or "US Dollar"
    }

    public String getFirstProductPriceText() {
        return getText(firstProductPrice);
    }
}
