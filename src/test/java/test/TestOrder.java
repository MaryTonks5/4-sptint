package test;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.MainPage;
import pages.OrderPage;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class TestOrder extends TestBase {

    // Параметры для теста
    private final boolean useTopButton; // true - верхняя кнопка, false - нижняя
    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String date;
    private final String rentalPeriod;
    private final String scooterColor;
    private final String comment;

    public TestOrder(boolean useTopButton, String name, String surname, String address,
                     String metroStation, String phone, String date, String rentalPeriod,
                     String scooterColor, String comment) {
        this.useTopButton = useTopButton;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.date = date;
        this.rentalPeriod = rentalPeriod;
        this.scooterColor = scooterColor;
        this.comment = comment;
    }

    // Два набора тестовых данных для параметризации
    @Parameterized.Parameters(name = "Кнопка: {0}, Данные: набор {index}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                // Тест 1: Верхняя кнопка, первый набор данных
                {true, "Иван", "Иванов", "ул. Ленина, д.1", "Сокольники",
                        "+79991112233", "20.05.2024", "сутки", "black",
                        "Позвонить за час"},

                // Тест 2: Нижняя кнопка, второй набор данных
                {false, "Мария", "Иванова", "пр. Мира, д.15", "Черкизовская",
                        "+79994445566", "25.05.2024", "трое суток", "grey",
                        "Оставить у двери"}
        });
    }

    @Test
    public void testOrderScooterPositiveFlow() {
        MainPage mainPage = new MainPage(driver);
        OrderPage orderPage = new OrderPage(driver);

        // Шаг 1: Клик по кнопке "Заказать" (верхней или нижней)
        mainPage.clickOrder(useTopButton);

        // Шаг 2: Заполнение первой формы заказа
        orderPage.fillFirstForm(name, surname, address, phone, metroStation);

        // Шаг 3: Заполнение второй формы заказа
        orderPage.fillSecondForm(date, rentalPeriod, scooterColor, comment);

        // Шаг 4: Подтверждение заказа во всплывающем окне
        orderPage.confirmOrder();

        // Шаг 5: Проверка успешного оформления заказа
        boolean isSuccess = orderPage.isOrderSuccess();

        Assert.assertTrue("Заказ должен быть успешно оформлен", isSuccess);
    }
}
