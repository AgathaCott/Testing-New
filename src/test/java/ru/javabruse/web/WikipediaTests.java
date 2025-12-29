package ru.javabruse.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import ru.javabruse.pages.WikipediaPage;
import ru.javabruse.utils.WebDriverFactory;

public class WikipediaTests {

    private WebDriver driver;
    private WikipediaPage wikipediaPage;

    @BeforeClass
    public void setUpClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createChromeDriver();
        wikipediaPage = new WikipediaPage(driver);
    }

    @Test(priority = 1, description = "Проверка загрузки главной страницы и отображения основных элементов")
    public void testMainPageLoadsSuccessfully() {
        wikipediaPage.openMainPage();
        
        Assert.assertTrue(
            wikipediaPage.isPageLoaded(),
            "Главная страница Wikipedia не загрузилась или основной контент не отображается"
        );
    }

    @Test(priority = 2, description = "Проверка функционала поиска статей", dataProvider = "searchQueries")
    public void testSearchFunctionality(String query, String expectedTitle) {
        wikipediaPage.open();
        wikipediaPage.searchFor(query);

        String actualTitle = wikipediaPage.getArticleTitle();

        Assert.assertEquals(
            actualTitle,
            expectedTitle,
            String.format("Поиск не удался. Ожидался заголовок: '%s', но получен: '%s'", expectedTitle, actualTitle)
        );
    }

    @Test(priority = 3, description = "Проверка навигации на случайную страницу")
    public void testRandomPageNavigation() {
        wikipediaPage.openMainPage();
        String originalUrl = wikipediaPage.getCurrentUrl();

        wikipediaPage.navigateToRandomPage();
        String newUrl = wikipediaPage.getCurrentUrl();

        Assert.assertNotEquals(
            newUrl,
            originalUrl,
            "Переход на случайную страницу не произошел (URL не изменился)"
        );
        Assert.assertTrue(
            wikipediaPage.isPageLoaded(),
            "Случайная страница не загрузилась корректно"
        );
    }

    @Test(priority = 4, description = "Проверка доступности и интерактивности поля поиска")
    public void testSearchInputInteractivity() {
        wikipediaPage.openMainPage();

        Assert.assertTrue(
            wikipediaPage.isSearchInputAvailable(),
            "Поле поиска не отображается или недоступно для ввода"
        );
    }

    @DataProvider(name = "searchQueries")
    public Object[][] getSearchQueries() {
        return new Object[][] {
            {"Никола Тесла", "Тесла, Никола"},
            {"Мария Склодовская-Кюри", "Склодовская-Кюри, Мария"},
            {"Альберт Эйнштейн", "Эйнштейн, Альберт"}
        };
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}