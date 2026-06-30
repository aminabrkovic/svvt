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
import java.util.List;

public class BershkaRegistration {
    private static WebDriver driver;
    private static WebDriverWait wait;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void testBershkaRegistration() throws InterruptedException {
        driver.get("https://www.bershka.com/ba/h-woman.html");
        System.out.println("Home page opened.");

        try {
            WebElement cookies = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-accept-btn-handler")));
            cookies.click();
            System.out.println("Cookies accepted.");
        } catch (Exception e) {
            System.out.println("Cookie banner not visible, continuing.");
        }

        WebElement prijaviSe = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"main-container\"]/div[2]/header/div/div[1]/nav[2]/ul/li[3]/div/a")
        ));
        Actions actions = new Actions(driver);
        actions.moveToElement(prijaviSe).click().perform();
        System.out.println("Clicked 'Prijavi se' via hover.");

        Thread.sleep(2000);

        WebElement registrujSe = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"login\"]/div[2]/fieldset/div[5]/div/div/span/a/span/span[2]")
        ));
        registrujSe.click();
        System.out.println("Clicked 'Registrujte se'.");

        Thread.sleep(2000);

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("register_email")));
        emailInput.sendKeys("monaomeragic27@gmail.com");

        WebElement passwordInput = driver.findElement(By.id("register_password"));
        passwordInput.sendKeys("Burch2025!");

        System.out.println("Email and password entered.");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (WebElement box : checkboxes) {
            if (!box.isSelected()) {
                box.click();
                Thread.sleep(500);
            }
        }

        WebElement submitBtn = driver.findElement(By.id("register_submit"));
        submitBtn.click();
        System.out.println("Registration submitted! Please check your email (monaomeragic27@gmail.com) to confirm the account
        before logging in.");

        Thread.sleep(5000);
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}