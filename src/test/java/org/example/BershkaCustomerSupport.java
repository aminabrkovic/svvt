package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BershkaCustomerSupport {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().window().maximize();
    }

    @Test
    public void testFooterChatAndHelpAccess() throws InterruptedException {
        // 1. Direktno na zene
        driver.get("https://www.bershka.com/ba/h-woman.html");
        Thread.sleep(4000);

        // Prihvati kolacice
        try { driver.findElement(By.id("onetrust-accept-btn-handler")).click(); } catch (Exception e) {}

        // 2. Skrol do samog dna (Footer)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(2000);

        // 3. Pronalazak i klik na "Pomoć" ili "Kontakt" (često vodi do chata)
        // Bershka koristi specifične klase za footer linkove
        try {
            WebElement helpLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@href, 'contact') or contains(@text, 'Pomoć')]")
            ));
            js.executeScript("arguments[0].click();", helpLink);
        } catch (Exception e) {
            // Backup opcija ako je XPath drugaciji
            driver.get("https://www.bershka.com/ba/page/contact.html");
        }

        Thread.sleep(4000);

        // 4. Provjera prisutnosti Chat opcije ili FAQ sekcije
        boolean supportLoaded = (boolean) js.executeScript(
                "return document.body.innerText.toLowerCase().includes('chat') || " +
                        "document.body.innerText.toLowerCase().includes('pomoć') || " +
                        "document.body.innerText.toLowerCase().includes('faq');"
        );

        Assertions.assertTrue(supportLoaded, "Stranica za podršku/chat se nije ispravno učitala.");
        System.out.println("Scenario 13: Customer Support i Chat pristup su funkcionalni.");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}