package pages;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait shortWait;

    // ---------- Locators ----------
    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement emailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement passwordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = "button.fc-cta-consent")
    private WebElement consentButton;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    // ---------- Constructor ----------
    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
        PageFactory.initElements(driver, this);
    }

    // ---------- Login actions ----------
    public void openWebsite(String url) {
        driver.get(url);
    }

    public void closePopupIfPresent() {
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(consentButton));
            safeClick(consentButton);
        } catch (TimeoutException e) {
            // popup yoxdur
        }
    }

    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink));
        safeClick(signupLoginLink);
    }

    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).clear();
        emailInput.sendKeys(email);

        wait.until(ExpectedConditions.visibilityOf(passwordInput)).clear();
        passwordInput.sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        safeClick(loginButton);
    }

    /** Saytı açır, popup-ları bağlayır və login edir. */
    public void openAndLogin(String url, String email, String password) {
        openWebsite(url);
        closePopupIfPresent();
        clickSignupLogin();
        closePopupIfPresent();
        login(email, password);
    }

    // ---------- Logout actions ----------
    public boolean isLogoutVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logoutLink));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        safeClick(logoutLink);
    }

    public boolean isLoginPageDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("/login"));
            wait.until(ExpectedConditions.visibilityOf(loginButton));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------- Helper ----------
    private void safeClick(WebElement element) {
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}