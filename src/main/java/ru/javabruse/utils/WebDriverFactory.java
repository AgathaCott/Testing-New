package ru.javabruse.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class WebDriverFactory {
    
    private static final int DEFAULT_IMPLICIT_WAIT_SECONDS = 10;
    private static final int DEFAULT_PAGE_LOAD_TIMEOUT_SECONDS = 30;
    
    private WebDriverFactory() {
    }
    
    public static WebDriver createChromeDriver() {
        ChromeOptions options = configureChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        configureTimeouts(driver);
        return driver;
    }
    
    private static ChromeOptions configureChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-blink-features=AutomationControlled");
        return options;
    }
    
    private static void configureTimeouts(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(DEFAULT_IMPLICIT_WAIT_SECONDS));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(DEFAULT_PAGE_LOAD_TIMEOUT_SECONDS));
    }
}