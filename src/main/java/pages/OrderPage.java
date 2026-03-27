package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // увеличенный таймаут
    }

    // Первая форма
    private final By firstName = By.xpath("//input[@placeholder='* Имя']");
    private final By lastName = By.xpath("//input[@placeholder='* Фамилия']");
    private final By address = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metro = By.xpath("//input[@placeholder='* Станция метро']");
    private final By metroList = By.cssSelector(".select-search__select");
    private final By phone = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextBtn = By.xpath("//button[text()='Далее']");

    // Вторая форма
    private final By date = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final By period = By.className("Dropdown-control");
    private final By colorBlack = By.id("black");
    private final By colorGrey = By.id("grey");
    private final By comment = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private final By finalOrderButton = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM' and text()='Заказать']");

    // Окно подтверждения
    private final By yesBtn = By.xpath("//button[text()='Да']");

    // Модальное окно успеха
    private final By successModal = By.className("Order_ModalHeader__3FDaJ");

    // Методы
    public void fillFirstForm(String name, String surname, String addr,
                              String phoneNumber, String metroStation) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(name);
        driver.findElement(lastName).sendKeys(surname);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(phone).sendKeys(phoneNumber);

        driver.findElement(metro).sendKeys(metroStation);
        wait.until(ExpectedConditions.elementToBeClickable(metroList)).click();

        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
    }

    public void fillSecondForm(String dateStr, String rentalPeriod,
                               String scooterColor, String commentText) {

        WebElement dateField = wait.until(ExpectedConditions.visibilityOfElementLocated(date));
        dateField.sendKeys(dateStr);
        dateField.sendKeys(Keys.ENTER);

        driver.findElement(period).click();

        // Выбираем период аренды
        List<WebElement> options = driver.findElements(By.className("Dropdown-option"));
        boolean selected = false;
        for (WebElement opt : options) {
            if (opt.getText().contains(rentalPeriod)) {
                wait.until(ExpectedConditions.elementToBeClickable(opt)).click();
                selected = true;
                break;
            }
        }
        if (!selected) {
            throw new NoSuchElementException("Не найден период аренды: " + rentalPeriod);
        }

        // Цвет самоката
        if ("black".equalsIgnoreCase(scooterColor)) {
            wait.until(ExpectedConditions.elementToBeClickable(colorBlack)).click();
        } else if ("grey".equalsIgnoreCase(scooterColor)) {
            wait.until(ExpectedConditions.elementToBeClickable(colorGrey)).click();
        }

        // Комментарий
        if (commentText != null && !commentText.isEmpty()) {
            driver.findElement(comment).sendKeys(commentText);
        }

        // Клик по кнопке Заказать
        WebElement finalBtn = wait.until(ExpectedConditions.elementToBeClickable(finalOrderButton));
        finalBtn.click();
    }

    public void confirmOrder() {
        // Ждём появления кнопки "Да" и кликаем по ней безопасно
        WebElement yesButton = wait.until(ExpectedConditions.visibilityOfElementLocated(yesBtn));
        wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        // Дополнительно: небольшой sleep для анимаций
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        yesButton.click();
    }

    public boolean isOrderSuccess() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(successModal)).getText();
        return text.contains("Заказ оформлен");
    }
}

