package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShoppingCartPage extends BasePage {
    By cartLink = By.cssSelector("a[href='/cart']");
    By productCell = By.cssSelector("td.product a");
    By qtyInput = By.cssSelector("input.qty-input");
    By updateCartBtn = By.name("updatecart");

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        click(cartLink);
    }

    public boolean isProductInCart() {
        return isDisplayed(productCell);
    }

    public String getProductNameInCart() {
        return getText(productCell);
    }

    public void changeQuantity(String qty) {
        type(qtyInput, qty);
        click(updateCartBtn);
    }
}

