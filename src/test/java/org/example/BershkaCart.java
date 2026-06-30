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

public class BershkaCart {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        // Postavi putanju do svog chromedrivera
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    @Test
    public void testShoppingBasketFlow() throws InterruptedException {

        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception e) {
            System.out.println("Kolačići se nisu pojavili.");
        }

        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"aria-desktop-menu\"]/div[1]/ul/li[1]/div[1]/a"))).click();

        Thread.sleep(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), 'Jakne')]"))).click();
        System.out.println("Kategorija 'Jakne' uspješno otvorena.");

        Thread.sleep(5000);
        try {
            WebElement prvaJaknaLi = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[@id=\"main-content\"]/div/div[1]/div[2]/section[1]/div/div/ul/li[1]")));


            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", prvaJaknaLi);
            Thread.sleep(1500);
            WebElement linkJakne = prvaJaknaLi.findElement(By.cssSelector("a, img"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", linkJakne);
            System.out.println("Jakna otvorena.");
        } catch (Exception e) {
            System.out.println("Problem s otvaranjem jakne: " + e.getMessage());
        }

        // Odabir veličine
        Thread.sleep(5000);
        boolean velicinaOdabrana = false;

        String[] xpathsZaVelicine = {
                "//*[@id=\"main-content\"]/section/div/div[1]/div[1]/section/div[2]/section[1]/div[1]/div/div[4]/button", // S
                "//button[contains(@aria-label, 'M') and not(contains(@class,'disabled'))]",
                "//button[contains(@aria-label, 'L') and not(contains(@class,'disabled'))]",
                "//button[contains(@class,'size-item') and not(contains(@class,'disabled'))]" // Bilo koja dostupna
        };

        for (String xpath : xpathsZaVelicine) {
            try {
                List<WebElement> gumbi = driver.findElements(By.xpath(xpath));
                if (!gumbi.isEmpty() && gumbi.get(0).isEnabled()) {
                    WebElement vel = gumbi.get(0);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", vel);
                    Thread.sleep(1000);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", vel);
                    System.out.println("Veličina uspješno odabrana.");
                    velicinaOdabrana = true;
                    break;
                }
            } catch (Exception e) {

            }
        }

        if (!velicinaOdabrana) {
            System.out.println("Upozorenje: Nijedna veličina nije odabrana!");
        }

        Thread.sleep(3000);


        try {
            WebElement dodajBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//*[@id=\"main-content\"]/section/div/div[1]/div[1]/section/div[2]/section[2]/button")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dodajBtn);
            System.out.println("Uspješno kliknuto na DODAJ.");
        } catch (Exception e) {
            System.out.println("Greška kod dodavanja u korpu: " + e.getMessage());
        }
        Thread.sleep(4000);
        driver.get("https://www.bershka.com/ba/checkout/cart");
        System.out.println("Test završen, prikazana je košarica.");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            // driver.quit(); // da browser ostane otvoren nakon testa
        }
    }
}