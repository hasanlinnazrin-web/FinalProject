package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LogoutPage;

public class LogoutPageTest extends BaseTest {

    private static final String EMAIL = "nazrin.aliyeva1598@gmail.com";
    private static final String PASSWORD = "12345678";

    private LogoutPage logoutPage;

    @BeforeMethod
    public void prepare() {
        logoutPage = new LogoutPage(driver);

        logoutPage.openAndLogin(BASE_URL, EMAIL, PASSWORD);
        Assert.assertTrue(logoutPage.isLogoutVisible(), "Login uğursuz oldu - Logout görünmür");
    }

    @Test
    public void logoutTest() {
        logoutPage.clickLogout();
        Assert.assertTrue(logoutPage.isLoginPageDisplayed(), "Logout işləmədi - login səhifəsi açılmadı");
    }
}