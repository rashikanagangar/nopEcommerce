package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CompareProductsPage extends BasePage {
    By addToCompareButton = By.cssSelector("button.add-to-compare-list-button");
    By compareLink = By.cssSelector("a[href='/compareproducts']");
    By comparedProducts = By.cssSelector("table.compare-products-table td.product a");

    public CompareProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addToCompare() {
        click(addToCompareButton);
    }

    public void openCompare() {
        click(compareLink);
    }

    public boolean hasComparedProducts() {
        return isDisplayed(comparedProducts);
    }
}
