package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    By checkoutButton = By.cssSelector("button.checkout-button");
    By billingContinue = By.cssSelector("button[name='save']");
    By shippingMethodContinue = By.cssSelector("button[name='save-shipping-method']");
    By paymentMethodContinue = By.cssSelector("button[name='save-payment-method']");
    By paymentInfoContinue = By.cssSelector("button[name='save-payment-info']");
    By confirmOrderButton = By.cssSelector("button.confirm-order-next-step-button");
    By orderCompletion = By.cssSelector("div.section.order-completed");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void startCheckout() {
        click(checkoutButton);
    }

    public void completeGuestCheckoutIfPresent() {
        // For demo purposes keep it shallow — click continues if present
        try { click(billingContinue); } catch (Exception ignored) {}
        try { click(shippingMethodContinue); } catch (Exception ignored) {}
        try { click(paymentMethodContinue); } catch (Exception ignored) {}
        try { click(paymentInfoContinue); } catch (Exception ignored) {}
        try { click(confirmOrderButton); } catch (Exception ignored) {}
    }

    public boolean isOrderCompleted() {
        return isDisplayed(orderCompletion);
    }
}
