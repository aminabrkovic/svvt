package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Collections;
import java.util.Random;

public class BershkaNewsletter {
    private static WebDriver driver;
    private static WebDriverWait wait;
    private static Random random = new Random();

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Brisanje tragova automatizacije
        ((JavascriptExecutor) driver).executeScript("Object.defineProperty(navigator, 'webdriver', {get: function() { return undefined; }})");
    }

    // Metoda za kucanje sa nasumičnim pauzama (između 100ms i 300ms)
    public void typeLikeHuman(WebElement element, String text) throws InterruptedException {
        for (char c : text.toCharArray()) {
            element.sendKeys(String.valueOf(c));
            Thread.sleep(100 + random.nextInt(200));
        }
    }

    @Test
    public void testNewsletterFinalAttempt() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        try {
            // Smart Scroll
            WebElement openBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='main-content']/div/section/div/a")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", openBtn);
            Thread.sleep(2500);

            Actions actions = new Actions(driver);
            actions.moveToElement(openBtn).click().perform();
            System.out.println("Otvaranje forme...");


            WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='newsletter-subscription_email']")));
            typeLikeHuman(email, "monaomeragic27@gmail.com");

            WebElement birthdate = driver.findElement(By.xpath("//*[@id='newsletter-subscription_birthdate']"));
            typeLikeHuman(birthdate, "2705");
            Thread.sleep(1000);

            WebElement zena = driver.findElement(By.xpath("//*[@id='Žena']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", zena);
            Thread.sleep(800);

            WebElement privacy = driver.findElement(By.xpath("//*[@id='newsletter-subscription_privacyPolicyAccepted']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", privacy);
            Thread.sleep(1500);

            WebElement submit = driver.findElement(By.xpath("//*[@id='newsletter-subscription_submit']"));

            submit.sendKeys(Keys.ENTER);

            System.out.println("Forma poslana. Provjeri rezultat na ekranu.");

        } catch (Exception e) {
            System.out.println("Greška tokom testa: " + e.getMessage());
        }

        Thread.sleep(7000);
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}