//package Pages;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.List;
//
//public class ContactUsPage {
//
//    protected final WebDriver driver;
//    protected final WebDriverWait wait;
//    protected final WebDriverWait shortWait;
//
//    private final String URL = "https://automationexercise.com/";
//
//    // LOCATORS
//
//    @FindBy(css = "a[href='/contact_us']")
//    private WebElement contactButton;
//
//    @FindBy(css = "input[data-qa='name']")
//    private WebElement nameInput;
//
//    @FindBy(css = "input[data-qa='email']")
//    private WebElement emailInput;
//
//    @FindBy(css = "input[data-qa='subject']")
//    private WebElement subjectInput;
//
//    @FindBy(css = "input[data-qa='message']")
//    private WebElement subjectMessage;
//
//    @FindBy(name="upload_file")
//    private WebElement uploadFile;
//
//    @FindBy(css = "input[data-qa='submit-button']")
//    private WebElement submitButton;
//
//
//    // ---------- Constructor ----------
//    public LoginPage(WebDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//        PageFactory.initElements(driver, this);
//    }
//
//    // ---------- Köməkçi metodlar ----------
//    private void removeAds() {
//        String script =
//                "document.querySelectorAll("
//                        + "'ins.adsbygoogle, iframe[id^=aswift], iframe[id^=google_ads], "
//                        + "#ad_position_box, .google-auto-placed'"
//                        + ").forEach(function(e){ e.remove(); });";
//        ((JavascriptExecutor) driver).executeScript(script);
//    }
//
//    private void jsClick(WebElement element) {
//        removeAds();
//        wait.until(ExpectedConditions.visibilityOf(element));
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
//        js.executeScript("arguments[0].click();", element);
//    }
//
//    private void type(WebElement element, String text) {
//        wait.until(ExpectedConditions.visibilityOf(element));
//        element.clear();
//        element.sendKeys(text);
//    }
//
//    // ---------- Səhifə addımları ----------
//
//    /** Cookie popup və reklam popup-unu (dismiss-button-element) gözləmədən bağlayır. */
//    public void closePopupIfPresent() {
//        try {
//            // 1. Cookie consent
//            List<WebElement> consent = driver.findElements(By.cssSelector("button.fc-cta-consent"));
//            if (!consent.isEmpty() && consent.get(0).isDisplayed()) {
//                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", consent.get(0));
//            }
//
//            // 2. Reklam popup-u: əvvəl əsas səhifədə axtarır
//            By dismiss = By.id("dismiss-button-element");
//            List<WebElement> found = driver.findElements(dismiss);
//            if (!found.isEmpty() && found.get(0).isDisplayed()) {
//                found.get(0).click();
//                return;
//            }
//
//            // 3. Tapılmadısa iframe-lərin içində axtarır
//            List<WebElement> frames = driver.findElements(By.tagName("iframe"));
//            for (WebElement frame : frames) {
//                try {
//                    driver.switchTo().frame(frame);
//                    List<WebElement> inFrame = driver.findElements(dismiss);
//                    if (!inFrame.isEmpty() && inFrame.get(0).isDisplayed()) {
//                        inFrame.get(0).click();
//                        driver.switchTo().defaultContent();
//                        return;
//                    }
//                } catch (Exception ignored) {
//                    // bu iframe keçilmədi, növbətiyə bax
//                } finally {
//                    driver.switchTo().defaultContent();
//                }
//            }
//        } catch (Exception ignored) {
//            // popup yoxdur
//            driver.switchTo().defaultContent();
//        }
//    }
//
//
//
//    public void enterEmail(String email) {
//        type(loginEmailInput, email);
//    }
