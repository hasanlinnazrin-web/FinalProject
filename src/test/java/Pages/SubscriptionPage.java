package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SubscriptionPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait shortWait;

    private final String URL = "https://automationexercise.com/";

    // LOCATORS

    @FindBy(id = "susbscribe_email")
    private WebElement emailInput;

    @FindBy(id = "subscribe")
    private WebElement subscribeButton;

    @FindBy(id = "success-subscribe")
    private WebElement successMessage;

    // CONSTRUCTOR

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));

        PageFactory.initElements(driver, this);
    }

    // ACTIONS

    public SubscriptionPage open() {
        driver.get(URL);
        return this;
    }

    public SubscriptionPage scrollToBottom() {
        ((JavascriptExecutor) driver)
                .executeScript("window.scrollTo(0, document.body.scrollHeight);");

        wait.until(ExpectedConditions.visibilityOf(emailInput));
        return this;
    }

    public SubscriptionPage enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput));
        emailInput.clear();
        emailInput.sendKeys(email);
        return this;
    }

    public SubscriptionPage clickSubscribe() {
        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton)).click();
        return this;
    }

    // ASSERTION HELPERS

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage))
                .getText().trim();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            shortWait.until(ExpectedConditions.visibilityOf(successMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
