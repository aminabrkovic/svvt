package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BershkaFooter {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        // KLJUČNA LINIJA ZA POPRAVAK GREŠKE:
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        ((JavascriptExecutor) driver).executeScript("Object.defineProperty(navigator, 'webdriver', {get: function() { return undefined; }})");
    }

    @BeforeEach
    public void navigate() {
        driver.get("https://www.bershka.com/ba/h-woman.html");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}
    }

    @Test
    public void testFooterPresence() throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);
        WebElement footer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("footer")));
        Assertions.assertTrue(footer.isDisplayed());
    }

    @Test
    public void testSocialMediaLinks() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        String[] platforms = {"facebook.com", "instagram.com", "tiktok.com", "youtube.com"};

        for (String platform : platforms) {
            WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//footer//a[contains(@href, '" + platform + "')]")));
            Assertions.assertTrue(link.isDisplayed());
        }
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}