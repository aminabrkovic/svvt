package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BershkaRegion {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void testChangeRegionWithSearch() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        WebElement footerBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='main-container']/footer/div/div[2]/div[2]/div/button")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", footerBtn);

        WebElement dropdownTrigger = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='bds-dropdown-trigger-2']")));
        dropdownTrigger.click();
        Thread.sleep(1000);

        new Actions(driver).sendKeys("Croatia").perform();
        Thread.sleep(1500);

        WebElement croatiaResult = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(), 'Croatia')]")));
        croatiaResult.click();

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='main-container']/div[7]/div[2]/div[2]/div[2]/button")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        Thread.sleep(5000);
        Assertions.assertTrue(driver.getCurrentUrl().contains("/hr/"));
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}