package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    By email = By.id("Email");
    By password = By.id("Password");
    By loginButton = By.cssSelector("button.login-button");
    By logoutLink = By.cssSelector("a[href='/logout']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String userEmail, String pwd) {
        type(email, userEmail);
        type(password, pwd);
        click(loginButton);
    }

    public boolean isLoggedIn() {
        return isDisplayed(logoutLink);
    }
}
