package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {
    private String baseURL = "https://demo.nopcommerce.com";

    By registerLink = By.cssSelector("a[href='/register']");
    By loginLink = By.cssSelector("a[href='/login']");
    By searchBox = By.id("small-searchterms");
    By searchButton = By.cssSelector("button[type='submit'][value='Search']");
    By currencyDropdown = By.id("customerCurrency");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToHome() {
        driver.get(baseURL);
    }

    public void openRegister() { click(registerLink); }
    public void openLogin() { click(loginLink); }

    public void search(String text) {
        type(searchBox, text);
        try {
            click(By.cssSelector("button[type='submit']"));
        } catch (Exception e) {
            click(searchButton);
        }
    }

    public void changeCurrency(String currency) {
        Select select = new Select(el(currencyDropdown));
        select.selectByVisibleText(currency);
    }

    public void openCategory(String categoryRelativeUrl) {
        driver.get(baseURL + categoryRelativeUrl);
    }

    public void openProduct(String productRelativeUrl) {
        driver.get(baseURL + productRelativeUrl);
    }
}
