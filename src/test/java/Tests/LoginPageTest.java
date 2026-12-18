package Tests;

import Base.BaseTest;
import Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    private static final String VALID_EMAIL = "nazrin.aliyeva1598@gmail.com";
    private static final String VALID_PASSWORD = "12345678";

    private LoginPage openLoginForm() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get("https://automationexercise.com/");
        loginPage.closePopupIfPresent();
        loginPage.openSignupPage();
        loginPage.closePopupIfPresent();
        return loginPage;
    }

    @Test(groups = {"ui", "smoke"})
    public void validLoginTest() {
        LoginPage loginPage = openLoginForm();

        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        Assert.assertTrue(loginPage.isLoggedIn(), "Düzgün məlumatla giriş alınmadı!");
    }

    @DataProvider(name = "invalidData")
    public Object[][] invalidData() {
        return new Object[][]{
                {VALID_EMAIL, "SehvParol123"},                                            // düzgün email, yanlış parol
                {"yoxdur" + System.currentTimeMillis() + "@gmail.com", VALID_PASSWORD},   // mövcud olmayan email
                {"yoxdur@gmail.com", "SehvParol123"}                                      // hər ikisi yanlış
        };
    }

    @Test(groups = {"ui", "negative"}, dataProvider = "invalidData")
    public void invalidLoginTest(String email, String password) {
        LoginPage loginPage = openLoginForm();

        loginPage.login(email, password);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Xəta mesajı görünmədi!");
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Your email or password is incorrect!");
    }
}