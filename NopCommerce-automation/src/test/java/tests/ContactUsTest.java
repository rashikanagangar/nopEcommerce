package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class ContactUsTest extends TestBase {

    @Test
    public void sendContactUs() throws Exception {
        HomePage home = new HomePage(driver);
        home.goToHome();

        ContactUsPage cu = new ContactUsPage(driver);
        cu.openContact();
        cu.sendContact("tester@example.com", "This is a test enquiry");
        Assert.assertTrue(cu.isContactSent(), "Contact us submission failed");
    }
}
