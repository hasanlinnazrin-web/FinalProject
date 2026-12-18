package Tests;

import Base.BaseTest;
import Pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {

    private static final String EXISTING_EMAIL = "nazrin.aliyeva1598@gmail.com";

    @Test(groups = {"ui", "smoke"})
    public void userRegistrationTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        driver.get("https://automationexercise.com/");
        registerPage.closePopupIfPresent();
        registerPage.openSignupPage();

        String name = "Nazrin";
        String email = "nazrin" + System.currentTimeMillis() + "@gmail.com";

        registerPage.enterSignupDetails(name, email);
        registerPage.selectGender();

        registerPage.enterAccountInformation(
                name,
                email,
                "Test12345",
                "15",
                "6",
                "1998"
        );

        registerPage.selectCheckboxes();

        registerPage.enterAddressInformation(
                "Nazrin",
                "Hasanli",
                "Test Company",
                "Baku, Azerbaijan",
                "Nizami Street",
                "India",
                "Baku",
                "Baku",
                "1000",
                "501234567"
        );

        registerPage.createAccount();

        Assert.assertTrue(
                registerPage.isAccountCreated(),
                "Account yaradilmadi!"
        );
    }

    @Test(groups = {"ui", "negative"})
    public void existingEmailRegistrationTest() {

        RegisterPage registerPage = new RegisterPage(driver);

        driver.get("https://automationexercise.com/");
        registerPage.closePopupIfPresent();
        registerPage.openSignupPage();

        registerPage.submitSignupForm("Nazrin", EXISTING_EMAIL);

        Assert.assertTrue(
                registerPage.isSignupErrorDisplayed(),
                "Mövcud email üçün xəta mesajı görünmədi!"
        );
        Assert.assertEquals(
                registerPage.getSignupErrorMessage(),
                "Email Address already exist!"
        );
    }
}