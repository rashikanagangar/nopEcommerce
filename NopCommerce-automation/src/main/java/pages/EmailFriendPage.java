package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmailFriendPage extends BasePage {
    By friendEmail = By.id("FriendEmail");
    By personalMessage = By.id("PersonalMessage");
    By sendEmailBtn = By.name("send-email");
    By result = By.cssSelector("div.result");

    public EmailFriendPage(WebDriver driver) {
        super(driver);
    }

    public void sendEmailToFriend(String friend, String message) {
        type(friendEmail, friend);
        type(personalMessage, message);
        click(sendEmailBtn);
    }

    public boolean isEmailSent() {
        return isDisplayed(result) && getText(result).toLowerCase().contains("your message has been sent");
    }
}
