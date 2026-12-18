package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ---------- Home / Signup ----------
    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    // Mövcud email ilə signup zamanı xəta mesajı
    @FindBy(css = "form[action='/signup'] p")
    private WebElement signupErrorMessage;

    // ---------- Account Information ----------
    @FindBy(id = "id_gender1")
    private WebElement genderMrRadio;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement optinCheckbox;

    // ---------- Address Information ----------
    @FindBy(id = "first_name")
    private WebElement firstNameField;

    @FindBy(id = "last_name")
    private WebElement lastNameField;

    @FindBy(id = "company")
    private WebElement companyField;

    @FindBy(id = "address1")
    private WebElement address1Field;

    @FindBy(id = "address2")
    private WebElement address2Field;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "zipcode")
    private WebElement zipcodeField;

    @FindBy(id = "mobile_number")
    private WebElement mobileField;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "h2[data-qa='account-created']")
    private WebElement accountCreatedTitle;

    // ---------- Constructor ----------
    public RegisterPage(WebDriver driver) {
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
    public void closePopupIfPresent() {
        try {
            List<WebElement> popups =
                    driver.findElements(By.cssSelector("button.fc-cta-consent"));
            if (!popups.isEmpty() && popups.get(0).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", popups.get(0));
            }
        } catch (Exception ignored) {
            // popup yoxdur
        }
    }

    public void openSignupPage() {
        jsClick(signupLoginLink);
        wait.until(ExpectedConditions.visibilityOf(signupNameInput));
    }

    public void enterSignupDetails(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        jsClick(signupButton);
        // Account Information formunun açılmasını gözləyir
        wait.until(ExpectedConditions.visibilityOf(passwordField));
    }

    /** Negativ test üçün: formu göndərir, növbəti səhifəni GÖZLƏMİR. */
    public void submitSignupForm(String name, String email) {
        type(signupNameInput, name);
        type(signupEmailInput, email);
        jsClick(signupButton);
    }

    public boolean isSignupErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(signupErrorMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSignupErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(signupErrorMessage)).getText();
    }

    public void selectGender() {
        jsClick(genderMrRadio);
    }

    public void enterAccountInformation(String name, String email, String password,
                                        String day, String month, String year) {
        // name və email bu formada artıq doldurulub (email readonly-dir), toxunmuruq
        type(passwordField, password);
        new Select(daysDropdown).selectByValue(day);
        new Select(monthsDropdown).selectByValue(month);
        new Select(yearsDropdown).selectByValue(year);
    }

    public void selectCheckboxes() {
        jsClick(newsletterCheckbox);
        jsClick(optinCheckbox);
    }

    public void enterAddressInformation(String firstName, String lastName, String company,
                                        String address1, String address2, String country,
                                        String state, String city, String zipcode,
                                        String mobile) {
        removeAds();
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(companyField, company);
        type(address1Field, address1);
        type(address2Field, address2);
        new Select(countryDropdown).selectByVisibleText(country);
        type(stateField, state);
        type(cityField, city);
        type(zipcodeField, zipcode);
        type(mobileField, mobile);
    }

    public void createAccount() {
        jsClick(createAccountButton);
    }

    public boolean isAccountCreated() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(accountCreatedTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}