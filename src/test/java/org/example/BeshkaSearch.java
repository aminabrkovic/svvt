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

public class BeshkaSearch {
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
    public void testSearchFlow() throws InterruptedException {

        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            WebElement cookies = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            cookies.click();
        } catch (Exception e) {
            // Ako nema kolačića, samo nastavi dalje
        }

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[1]/nav[2]/ul/li[1]/button")
        ));
        searchButton.click();

        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"input-search\"]")
        ));

        searchInput.sendKeys("haljina");
        Thread.sleep(500);
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
        System.out.println("Pretraga za 'haljina' je završena.");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testPartialSearchPants() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[1]/nav[2]/ul/li[1]/button")
        ));
        searchButton.click();

        Thread.sleep(1500);
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"input-search\"]")
        ));

        searchInput.sendKeys("pant");
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
        if (driver.getCurrentUrl().contains("pant") || driver.getPageSource().contains("pantalone")) {
            System.out.println("Partial Search 'pant' PASSED: Results found.");
        } else {
            System.out.println("Partial Search 'pant' FAILED: No results or irrelevant results.");
        }
    }
    @Test
    public void testNoResultsSearch() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");


        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[1]/nav[2]/ul/li[1]/button")));
        searchButton.click();

        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"input-search\"]")));
        searchInput.sendKeys("xyz123abc000");
        searchInput.sendKeys(Keys.ENTER);

        Thread.sleep(3000);


        try {
            WebElement noResultsMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class, 'search-empty')] | //p[contains(text(), 'nismo pronašli')]")));

            if (noResultsMsg.isDisplayed()) {
                System.out.println("Scenario 3.2.3 PASS: Sistem ispravno prikazuje poruku da nema rezultata.");
            }
        } catch (Exception e) {
            System.out.println("Scenario 3.2.3 FAIL: Poruka 'Nema rezultata' nije pronađena.");
        }
    }
}