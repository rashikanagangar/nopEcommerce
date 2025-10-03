package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import org.openqa.selenium.WebElement;

public class CategoriesPage extends BasePage {
    By categoryLinks = By.cssSelector("ul.top-menu.notmobile li a");

    public CategoriesPage(WebDriver driver) {
        super(driver);
    }

    public void openRandomCategory(int index) {
        List<WebElement> cats = driver.findElements(categoryLinks);
        if (cats.size() > 0) {
            int idx = Math.min(Math.max(0, index), cats.size() - 1);
            cats.get(idx).click();
        }
    }
}
