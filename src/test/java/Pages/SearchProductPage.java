
package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SearchProductPage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final WebDriverWait shortWait;

    private final String URL = "https://automationexercise.com/";

    // FIND LOCATORS

    @FindBy(css = "a[href='/products']")
    private WebElement productsButton;

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".productinfo p")
    private List<WebElement> productNames;

    @FindBy(css = ".features_items")
    private WebElement featuresItems;

    public SearchProductPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));

        PageFactory.initElements(driver, this);
    }

    // OPEN WEBSITE AND SEARCH PRODUCT

    public void openAndSearch(String keyword) {

        driver.get(URL);

        click(productsButton);

        type(searchInput, keyword);

        click(searchButton);

        wait.until(ExpectedConditions.visibilityOf(featuresItems));

        // SCROLL TO PRODUCTS SECTION

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                featuresItems
        );
    }

    // GET PRODUCT NAMES

    public List<String> getProductNames() {

        wait.until(ExpectedConditions.visibilityOfAllElements(productNames));

        List<String> names = new ArrayList<>();

        for (WebElement element : productNames) {

            names.add(element.getText().trim());
        }

        return names;
    }

    // CLICK METHOD

    protected void click(WebElement element) {

        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    // TYPE METHOD

    protected void type(WebElement element, String text) {

        wait.until(ExpectedConditions.visibilityOf(element));

        element.clear();

        element.sendKeys(text);
    }

    // OPEN METHOD

    public void open(String url) {

        driver.get(url);
    }
}
