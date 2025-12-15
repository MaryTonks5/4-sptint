package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы кнопок «Заказать»
    private final By orderButtonTop = By.xpath("(//button[text()='Заказать'])[1]");
    private final By orderButtonBottom = By.xpath("(//button[text()='Заказать'])[2]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /** Клик по кнопке "Заказать" — верхней или нижней */
    public void clickOrder(boolean useTopButton) {
        By buttonLocator = useTopButton ? orderButtonTop : orderButtonBottom;
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(buttonLocator));
        button.click();
    }

    /** Клик по вопросу */
    public void clickQuestion(int index) {
        By question = By.id("accordion__heading-" + index);

        WebElement questionElement =
                wait.until(ExpectedConditions.elementToBeClickable(question));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", questionElement);

        questionElement.click();
    }

    /** Получение текста ответа */
    public String getAnswer(int index) {
        By answer = By.id("accordion__panel-" + index);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(answer)).getText();
    }
}