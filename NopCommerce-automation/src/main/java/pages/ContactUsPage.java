package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage {
    By contactUsLink = By.cssSelector("a[href='/contactus']");
    By email = By.id("Email");
    By enquiry = By.id("Enquiry");
    By submit = By.cssSelector("button[name='send-email']");
    By result = By.cssSelector("div.result");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void openContact() {
        click(contactUsLink);
    }

    public void sendContact(String userEmail, String message) {
        type(email, userEmail);
        type(enquiry, message);
        click(submit);
    }

    public boolean isContactSent() {
        return isDisplayed(result);
    }
}
