package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PasswordRecoveryPage extends BasePage {
    By forgotPasswordLink = By.cssSelector("a[href='/passwordrecovery']");
    By emailField = By.id("Email");
    By recoverButton = By.cssSelector("button[type='submit']");
    By resultMessage = By.cssSelector("div.result");

    public PasswordRecoveryPage(WebDriver driver) {
        super(driver);
    }

    public void openRecovery() {
        click(forgotPasswordLink);
    }

    public void recover(String userEmail) {
        type(emailField, userEmail);
        click(recoverButton);
    }

    public boolean isRecoverySucceeded() {
        return isDisplayed(resultMessage);
    }
}
