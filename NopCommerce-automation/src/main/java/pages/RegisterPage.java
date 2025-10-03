package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    By genderMale = By.id("gender-male");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirmPassword = By.id("ConfirmPassword");
    By registerButton = By.id("register-button");
    By resultMessage = By.cssSelector("div.result");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String fName, String lName, String userEmail, String pwd) {
        click(genderMale);
        type(firstName, fName);
        type(lastName, lName);
        type(email, userEmail);
        type(password, pwd);
        type(confirmPassword, pwd);
        click(registerButton);
    }

    public boolean isRegistrationSuccessful() {
        return isDisplayed(resultMessage) && getText(resultMessage).contains("Your registration completed");
    }
}
