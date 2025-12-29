package ru.javabruse.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WikipediaPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private static final String BASE_URL = "https://ru.wikipedia.org/";
    private static final String MAIN_PAGE_URL = BASE_URL + "wiki/Заглавная_страница";
    private static final int WAIT_TIMEOUT_SECONDS = 15;

    @FindBy(id = "p-logo")
    private WebElement logo;

    @FindBy(id = "searchInput")
    private WebElement searchInput;

    @FindBy(id = "firstHeading")
    private WebElement articleHeading;

    @FindBy(id = "n-randompage")
    private WebElement randomPageLink;

    @FindBy(id = "bodyContent")
    private WebElement bodyContent;

    @FindBy(css = ".mw-headline")
    private WebElement headline;

    public WikipediaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
        PageFactory.initElements(driver, this);
    }

    public WikipediaPage openMainPage() {
        driver.get(MAIN_PAGE_URL);
        waitForPageLoad();
        return this;
    }

    public WikipediaPage open() {
        driver.get(BASE_URL);
        waitForPageLoad();
        return this;
    }

    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logo));
            return wait.until(ExpectedConditions.visibilityOf(bodyContent)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public WikipediaPage searchFor(String query) {
        wait.until(ExpectedConditions.visibilityOf(searchInput));
        searchInput.clear();
        searchInput.sendKeys(query);
        searchInput.submit();
        waitForPageLoad();
        return this;
    }

    public String getArticleTitle() {
        return wait.until(ExpectedConditions.visibilityOf(articleHeading))
                .getText()
                .trim();
    }

    public WikipediaPage navigateToRandomPage() {
        wait.until(ExpectedConditions.elementToBeClickable(randomPageLink)).click();
        waitForPageLoad();
        return this;
    }

    public boolean isSearchInputAvailable() {
        try {
            WebElement input = wait.until(ExpectedConditions.visibilityOf(searchInput));
            return input.isDisplayed() && input.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    private void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOf(bodyContent));
    }
}