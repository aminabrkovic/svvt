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
import java.util.List;

public class StoreAvailability {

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

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testStoreAvailability() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        Thread.sleep(2000);

        // Navigacija kroz meni
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='aria-desktop-menu']/div[1]/ul/li[1]/div[1]/a"))).click();
        Thread.sleep(2000);

        WebElement novaKolekcija = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='aria-desktop-menu']/div[1]/ul/li[1]/div[2]/div/ul/li[2]/div")));
        novaKolekcija.click();
        Thread.sleep(3000);

        WebElement sportskeMajice = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Sportske majice']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sportskeMajice);
        Thread.sleep(2000);
        sportskeMajice.click();

        // Odabir proizvoda
        Thread.sleep(4000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='main-content']//section[1]//ul/li[1]//a"))).click();

        // Dostupnost u prodavnici
        Thread.sleep(5000);
        WebElement dostupnostBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='main-content']/section/div/div[1]/div[1]/section/div[3]/section/ul/li[2]/div[2]/div[1]/div/p/button")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", dostupnostBtn);
        Thread.sleep(2000);
        dostupnostBtn.click();

        // Veličina i lokacija
        Thread.sleep(4000);
        List<WebElement> velicine = driver.findElements(By.xpath("//div[contains(@class, 'store-availability')]//button[not(contains(@class, 'disabled'))]"));
        if (!velicine.isEmpty()) {
            velicine.get(0).click();
            Thread.sleep(3000);
        }

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='location-input-address']")));
        input.click();
        input.clear();
        input.sendKeys("71000");
        input.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
    }
    @Test
    void testStoreAvailabilityFakeZip() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        Thread.sleep(2000);

        // Navigacija kroz meni
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='aria-desktop-menu']/div[1]/ul/li[1]/div[1]/a"))).click();
        Thread.sleep(2000);

        WebElement novaKolekcija = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='aria-desktop-menu']/div[1]/ul/li[1]/div[2]/div/ul/li[2]/div")));
        novaKolekcija.click();
        Thread.sleep(3000);

        WebElement sportskeMajice = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[normalize-space()='Sportske majice']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sportskeMajice);
        Thread.sleep(2000);
        sportskeMajice.click();

        // Odabir proizvoda
        Thread.sleep(4000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='main-content']//section[1]//ul/li[1]//a"))).click();

        // Dostupnost u prodavnici
        Thread.sleep(5000);
        WebElement dostupnostBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='main-content']/section/div/div[1]/div[1]/section/div[3]/section/ul/li[2]/div[2]/div[1]/div/p/button")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", dostupnostBtn);
        Thread.sleep(2000);
        dostupnostBtn.click();

        // Veličina i lokacija
        Thread.sleep(4000);
        List<WebElement> velicine = driver.findElements(By.xpath("//div[contains(@class, 'store-availability')]//button[not(contains(@class, 'disabled'))]"));
        if (!velicine.isEmpty()) {
            velicine.get(0).click();
            Thread.sleep(3000);
        }

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='location-input-address']")));
        input.click();
        input.clear();
        input.sendKeys("67534");
        input.sendKeys(Keys.ENTER);

        Thread.sleep(5000);
    }


}



