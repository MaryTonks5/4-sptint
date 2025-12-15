package test;

import constants.BaseURL;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class TestBase {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get(BaseURL.MAIN);

        // Подтверждение куки
        try {
            By cookie = By.id("rcc-confirm-button");
            wait.until(ExpectedConditions.elementToBeClickable(cookie)).click();
        } catch (Exception ignored) {}
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}