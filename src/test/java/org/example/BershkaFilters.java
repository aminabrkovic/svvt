package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BershkaFilters {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testMultiFilterMajice() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            WebElement cookies = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            cookies.click();
        } catch (Exception e) {}

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[1]/nav[2]/ul/li[1]/button")));
        searchButton.click();

        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"input-search\"]")));
        searchInput.sendKeys("majice");
        searchInput.sendKeys(Keys.ENTER);

        WebElement filterIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[3]/div/div[2]/div[2]/div/div/button")));
        filterIcon.click();

        Thread.sleep(3000);

        try {
            WebElement sizeAccordion = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("filter-section__button-size")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sizeAccordion);
            System.out.println("Veličina section expanded.");
            Thread.sleep(1500);

            WebElement sSizeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"filter-section-size\"]/div/div[4]/div/button")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", sSizeBtn);
            System.out.println("Size S selected.");
            Thread.sleep(1000);

            WebElement discountOpt = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(text(), 'S popustom')] | //div[contains(@class, 'filter-item')]//span[contains(text(),'popustom')]")));
            discountOpt.click();
            System.out.println("Discount filter applied.");

            WebElement showResultsBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id=\"main-content\"]/div/div/section/div[2]/div/nav/div/div/button[2]")));
            showResultsBtn.click();
            System.out.println("Final filter results displayed.");

        } catch (Exception e) {
            System.out.println("Filter error: " + e.getMessage());
        }

        Thread.sleep(5000);
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}