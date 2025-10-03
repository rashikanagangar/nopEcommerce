package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage extends BasePage {
    By wishlistLink = By.cssSelector("a[href='/wishlist']");
    By addToWishlistButton = By.cssSelector("button.add-to-wishlist-button");
    By wishlistProduct = By.cssSelector("td.product a");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public void addCurrentProductToWishlist() {
        click(addToWishlistButton);
    }

    public void openWishlist() {
        click(wishlistLink);
    }

    public boolean isProductInWishlist() {
        return isDisplayed(wishlistProduct);
    }
}
