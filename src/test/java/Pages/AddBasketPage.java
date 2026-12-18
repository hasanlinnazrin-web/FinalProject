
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

public class AddBasketPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private WebDriverWait shortWait;

    // ---------- Locators ----------

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = "a[href='/products']")
    private WebElement productsButton;

    @FindBy(css = "a.add-to-cart[data-product-id='1']")
    private WebElement addToCartButton;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement viewCartButton;


    // ---------- Constructor ----------

    public AddBasketPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));

        PageFactory.initElements(driver, this);
    }


    // ---------- Köməkçi metodlar ----------

    private void removeAds() {
        String script =
                "document.querySelectorAll(" +
                        "'ins.adsbygoogle, iframe[id^=aswift], iframe[id^=google_ads], " +
                        "#ad_position_box, .google-auto-placed'" +
                        ").forEach(function(e){ e.remove(); });";

        ((JavascriptExecutor) driver).executeScript(script);
    }

    private void jsClick(WebElement element) {
        removeAds();

        wait.until(ExpectedConditions.visibilityOf(element));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element
        );

        js.executeScript("arguments[0].click();", element);
    }

    private void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));

        element.clear();
        element.sendKeys(text);
    }


    // ---------- Popup bağlama ----------

    public void closePopupIfPresent() {

        try {
            // Cookie consent
            List<WebElement> consent =
                    driver.findElements(By.cssSelector("button.fc-cta-consent"));

            if (!consent.isEmpty() && consent.get(0).isDisplayed()) {
                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", consent.get(0));
            }

            // Reklam popup-u
            By dismiss = By.id("dismiss-button-element");

            List<WebElement> found = driver.findElements(dismiss);

            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                found.get(0).click();
                return;
            }

            // Iframe daxilində axtarış
            List<WebElement> frames =
                    driver.findElements(By.tagName("iframe"));

            for (WebElement frame : frames) {
                try {
                    driver.switchTo().frame(frame);

                    List<WebElement> inFrame =
                            driver.findElements(dismiss);

                    if (!inFrame.isEmpty() && inFrame.get(0).isDisplayed()) {
                        inFrame.get(0).click();
                        return;
                    }

                } catch (Exception ignored) {

                } finally {
                    driver.switchTo().defaultContent();
                }
            }

        } catch (Exception ignored) {
            driver.switchTo().defaultContent();
        }
    }


    // ---------- Login addımları ----------

    public void openSignupPage() {
        jsClick(signupLoginLink);

        wait.until(
                ExpectedConditions.visibilityOf(loginEmailInput)
        );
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


    // ---------- Add Basket addımları ----------



    public void clickProducts() {
        jsClick(productsButton);
    }

    public void clickAddToCart() {
        jsClick(addToCartButton);
    }

    public void clickViewCart() {
        jsClick(viewCartButton);
    }

}
