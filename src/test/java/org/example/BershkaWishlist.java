package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;

public class BershkaWishlist {
    private static WebDriver webDriver;

    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/monaomeragic/Downloads/chromedriver-mac/chromedriver");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");

        webDriver = new ChromeDriver(options);
        webDriver.manage().window().maximize();
    }

    @Test
    public void testBershkaFlow() throws InterruptedException {
        webDriver.get("https://www.bershka.com/ba/q/haljine");
        Thread.sleep(6000);

        JavascriptExecutor js = (JavascriptExecutor) webDriver;

        js.executeScript("window.scrollTo(0, 800);");
        Thread.sleep(3000);

        try {
            String cleanClickScript =
                    "var buttons = document.getElementsByTagName('button');" +
                            "var count = 0;" +
                            "for(var i=0; i < buttons.length; i++) {" +
                            "  var content = buttons[i].outerHTML.toLowerCase();" +
                            "  if(content.includes('wishlist') || content.includes('heart')) {" +
                            "    count++;" +
                            "    if(count === 2) { " +
                            "      buttons[i].scrollIntoView({block: 'center'});" +
                            "      setTimeout(function() { buttons[i].click(); }, 500);" +
                            "      return 'USPJREH';" +
                            "    }" +
                            "  }" +
                            "}" +
                            "return 'NAĐENO_SRCA: ' + count;";

            Object rezultat = js.executeScript(cleanClickScript);
            System.out.println("Status: " + rezultat);

            if(!rezultat.toString().equals("USPJREH")) {
                Assertions.fail("Test nije kliknuo: " + rezultat);
            }

        } catch (Exception e) {
            Assertions.fail("Greška: " + e.getMessage());
        }

        Thread.sleep(5000);
    }


    @AfterAll
    public static void tearDown() {
        if (webDriver != null) {
            webDriver.quit();
        }
    }
}