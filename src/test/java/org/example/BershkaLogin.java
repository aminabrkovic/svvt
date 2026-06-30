package org.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class BershkaCartDelete {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        // Promijeni putanju ako koristiš Windows
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testShoppingBasketDelete() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"aria-desktop-menu\"]/div[1]/ul/li[1]/div[1]/a"))).click();
        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), 'Jakne')]"))).click();

        Thread.sleep(4000);
        WebElement prvaJaknaLi = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[@id=\"main-content\"]/div/div[1]/div[2]/section[1]/div/div/ul/li[1]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", prvaJaknaLi);
        Thread.sleep(1000);
        prvaJaknaLi.findElement(By.cssSelector("a, img")).click();

        Thread.sleep(2000);
        List<WebElement> velicine = driver.findElements(By.xpath("//button[contains(@class, 'size-selector') or contains(@class, 'text-body')]"));
        boolean velicinaOdabrana = false;

        for (WebElement vel : velicine) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", vel);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", vel);
                velicinaOdabrana = true;
                break;
            } catch (Exception ignored) {}
        }

        if (!velicinaOdabrana) Assertions.fail("Nije moguće odabrati veličinu (nema dostupnih).");

        Thread.sleep(2000);
        WebElement dodajBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class, 'add-to-cart') or contains(text(), 'Dodaj')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dodajBtn);

        Thread.sleep(2000);
        driver.get("https://www.bershka.com/ba/checkout/shopcart");

        Thread.sleep(3000);
        try {
            WebElement minusBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[@id=\"main-content\"]/div/div/div[1]/div/div/div/div[3]/button[1]")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", minusBtn);
            Thread.sleep(1000);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", minusBtn);

        } catch (Exception e) {
            Assertions.fail("Dugme minus nije pronađeno: " + e.getMessage());
        }

        Thread.sleep(2000);
        boolean isCartEmpty = driver.getPageSource().contains("prazna") ||
                              driver.getPageSource().contains("empty") ||
                              driver.findElements(By.xpath("//*[contains(text(), 'prazna')]")).size() > 0;

        Assertions.assertTrue(isCartEmpty, "Košarica nije prazna nakon brisanja!");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}