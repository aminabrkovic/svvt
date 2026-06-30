package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class BershkaSecurity {
    private static WebDriver driver;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*", "--start-maximized");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testHttpsEnforcement() {
        driver.get("http://www.bershka.com/ba/h-woman.html");

        String currentUrl = driver.getCurrentUrl();
        Assertions.assertTrue(currentUrl.startsWith("https://"), "The site did not redirect to HTTPS!");
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}