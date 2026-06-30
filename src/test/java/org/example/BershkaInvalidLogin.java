package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BershkaInvalidLogin {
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
    public void testInvalidLogin() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");

        try {
            wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler"))).click();
        } catch (Exception ignored) {}

        WebElement profileIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='main-container']/div[2]/header/div/div[1]/nav[2]/ul/li[3]/div/a")));
        profileIcon.click();

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_email")));
        emailInput.sendKeys("test@user.com");

        WebElement passwordInput = driver.findElement(By.id("login_password"));
        passwordInput.sendKeys("WrongPass123" + Keys.ENTER);

        // Čekamo bilo koju poruku koja sadrži tekst greške
        WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'greske')] | //*[contains(text(), 'ispravni')] | //*[contains(@class, 'error')]")));

        Assertions.assertTrue(error.isDisplayed());

        // Ostavlja prozor otvoren 5 sekundi prije zatvaranja
        Thread.sleep(5000);
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) driver.quit();
    }
}