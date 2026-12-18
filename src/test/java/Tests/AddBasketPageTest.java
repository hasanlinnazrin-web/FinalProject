package Tests;

import Base.BaseTest;
import Pages.AddBasketPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddBasketPageTest extends BaseTest {

    // Öz hesabınızın məlumatlarını yazın
    private static final String EMAIL = "nazrin.aliyeva1598@gmail.com";
    private static final String PASSWORD = "12345678";

    @Test(groups = {"ui", "smoke"})
    public void addProductToBasket() {

        // Page obyektini yarat
        AddBasketPage basketPage = new AddBasketPage(driver);

        // Saytı aç
        driver.get("https://automationexercise.com");

        // Debug: brauzer hansı səhifədədir?
        System.out.println("START URL: " + driver.getCurrentUrl());
        System.out.println("START TITLE: " + driver.getTitle());

        // 1. Popup-ları bağla
        basketPage.closePopupIfPresent();

        // 2. Signup / Login səhifəsinə keç
        basketPage.openSignupPage();

        // 3. Login ol
        basketPage.login(EMAIL, PASSWORD);

        // Login-dən sonra yenə popup çıxa bilər
        basketPage.closePopupIfPresent();

        // Debug: brauzer hansı səhifədədir?
        System.out.println("CURRENT URL: " + driver.getCurrentUrl());
        System.out.println("PAGE TITLE: " + driver.getTitle());

        // 4. Products səhifəsinə keç
        basketPage.clickProducts();
        basketPage.closePopupIfPresent();

        // 5. Məhsulu səbətə əlavə et
        basketPage.clickAddToCart();

        // 6. Səbətə keç
        basketPage.clickViewCart();

        // 7. Cart səhifəsinin açıldığını yoxla
        Assert.assertTrue(
                driver.getCurrentUrl().contains("view_cart"),
                "Cart page did not open!"
        );
    }
}