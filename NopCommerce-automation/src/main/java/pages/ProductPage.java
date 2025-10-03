package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
    // Locators
    By addToCartButtonGeneric = By.cssSelector("button[id^='add-to-cart-button']");
    By productTitle = By.cssSelector("div.product-name h1");
    By emailAFriendLink = By.cssSelector("button.email-a-friend-button, a.email-a-friend");
    By addToWishlistBtn = By.cssSelector("button.add-to-wishlist-button");
    By addToCompareBtn = By.cssSelector("button.add-to-compare-list-button");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        click(addToCartButtonGeneric);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public void openEmailFriend() {
        try {
            click(emailAFriendLink);
        } catch (Exception ignored) { }
    }

    public void addToWishlist() {
        click(addToWishlistBtn);
    }

    public void addToCompare() {
        click(addToCompareBtn);
    }
}
