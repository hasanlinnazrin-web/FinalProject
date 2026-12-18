package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ---------- Locators ----------
    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    // Uğurlu girişdən sonra çıxan "Logout" linki
    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    // Yanlış giriş zamanı xəta mesajı
    @FindBy(css = "form[action='/login'] p")
    private WebElement loginErrorMessage;

    // ---------- Constructor ----------
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ---------- Köməkçi metodlar ----------
    private void removeAds() {
        String script =
                "document.querySelectorAll("
                        + "'ins.adsbygoogle, iframe[id^=aswift], iframe[id^=google_ads], "
                        + "#ad_position_box, .google-auto-placed'"
                        + ").forEach(function(e){ e.remove(); });";
        ((JavascriptExecutor) driver).executeScript(script);
    }

    private void jsClick(WebElement element) {
        removeAds();
        wait.until(ExpectedConditions.visibilityOf(element));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        js.executeScript("arguments[0].click();", element);
    }

    private void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    // ---------- Səhifə addımları ----------

    /** Cookie popup və reklam popup-unu (dismiss-button-element) gözləmədən bağlayır. */
    public void closePopupIfPresent() {
        try {
            // 1. Cookie consent
            List<WebElement> consent = driver.findElements(By.cssSelector("button.fc-cta-consent"));
            if (!consent.isEmpty() && consent.get(0).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", consent.get(0));
            }

            // 2. Reklam popup-u: əvvəl əsas səhifədə axtarır
            By dismiss = By.id("dismiss-button-element");
            List<WebElement> found = driver.findElements(dismiss);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                found.get(0).click();
                return;
            }

            // 3. Tapılmadısa iframe-lərin içində axtarır
            List<WebElement> frames = driver.findElements(By.tagName("iframe"));
            for (WebElement frame : frames) {
                try {
                    driver.switchTo().frame(frame);
                    List<WebElement> inFrame = driver.findElements(dismiss);
                    if (!inFrame.isEmpty() && inFrame.get(0).isDisplayed()) {
                        inFrame.get(0).click();
                        driver.switchTo().defaultContent();
                        return;
                    }
                } catch (Exception ignored) {
                    // bu iframe keçilmədi, növbətiyə bax
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
        } catch (Exception ignored) {
            // popup yoxdur
            driver.switchTo().defaultContent();
        }
    }

    public void openSignupPage() {
        jsClick(signupLoginLink);
        wait.until(ExpectedConditions.visibilityOf(loginEmailInput));
    }

    public void enterEmail(String email) {
        type(loginEmailInput, email);
    }

    public void enterPassword(String password) {
        type(loginPasswordInput, password);
    }

    public void clickLogin() {
        jsClick(loginButton);
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    /** Uğurlu giriş: Logout linki görünür. */
    public boolean isLoggedIn() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(logoutLink)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Yanlış giriş: xəta mesajı görünür. */
    public boolean isErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(loginErrorMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(loginErrorMessage)).getText();
    }
}