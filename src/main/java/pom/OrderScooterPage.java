package pom;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrderScooterPage {

    private final String url = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver webDriver;

    // Локаторы первой страницы заказа

    //Кнопка заказать верхняя
    private final By orderButton = By.xpath("//button[@class='Button_Button__ra12g']");
    //Кнопка заказать нижняя
    public final By orderButtonBottom = By.xpath("//button[contains(@class,'Button_Middle__1CSJM') and text()='Заказать']");
    //Скролл до Важных вопросов
    public final By question = By.xpath("//div[contains(@class,'Home_SubHeader__zwi_E') and text()='Вопросы о важном']");
    //Имя
    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    //Фамилия
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    //Адрес
    private final By addressInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //Ввод станции метро
    private final By metroInput = By.xpath("//input[@class= 'select-search__input']");
    //Клик по выбранной станции
    private final By metroClick = By.xpath("//div[@class= 'select-search__select']");
    // Ввод номера телефона
    private final By telephoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    //Закрыть куки
    private final By cookieButton = By.xpath("//button[@class='App_CookieButton__3cvqF']");
    //Кнопка далее
    private final By nextButton = By.xpath("//button[contains(@class, 'Button_Middle__1CSJM')]");

    // Локаторы второй страницы заказа

    //Ввод даты
    private final By dataInput = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    //Закрытие календаря
    private final By closeCalendar = By.xpath("//div[@class = 'Order_Header__BZXOb']");
    // Выпадающий список количества суток
    private final By timeInput = By.xpath("//div[@class = 'Dropdown-placeholder']");
    //Клик по выбранному количеству суток
    private final By chooseTimeInput = By.xpath("//div[contains(text(), 'двое суток')]");
    //Чекбокс черного цвета
    private final By blackCheckboxInput = By.xpath("//input[@id='black']");
    //Чекбокс серого цвета
    private final By greyCheckboxInput = By.xpath("//input[@id='grey']");
    // Кнопка заказать2
    private final By orderButtonFinish = By.xpath("//button[contains(@class,'Button_Middle__1CSJM') and text()='Заказать']");
    // Кнопка "да" в модалке подтверждения заказа
    private final By orderButtonConfirm = By.xpath("//button[contains(@class,'Button_Button__ra12g') and text()='Да']");
    //Текст подтверждения заказа
    private final By orderConfirmation = By.xpath("//div[contains(@class,'Order_ModalHeader__3FDaJ') and text()='Заказ оформлен']");


    public OrderScooterPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public OrderScooterPage open() {
        webDriver.get(url);
        return this;
    }

    //методы для первой страницы заказа

    //Клик по кнопке заказать верхней
    public OrderScooterPage clickOrderButton() {
        webDriver.findElement(orderButton).click();
        return this;
    }

    public OrderScooterPage scrollQuestion() {
        WebElement buttonElement = webDriver.findElement(question);
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", buttonElement);
        return this;
    }

    // Клик по кнопке заказать нижняя
    public OrderScooterPage clickOrderButtonBottom() {
        webDriver.findElement(orderButtonBottom).click();
        return this;
    }

    //ввод имени
    public OrderScooterPage enterNameInput(String text) {
        webDriver.findElement(nameInput).sendKeys(text);
        return this;
    }

    //ввод фамилии
    public OrderScooterPage enterSurnameInput(String text) {
        webDriver.findElement(surnameInput).sendKeys(text);
        return this;
    }

    //ввод адреса
    public OrderScooterPage enterAddressInput(String text) {
        webDriver.findElement(addressInput).sendKeys(text);
        return this;
    }

    //ввод станции метро
    public OrderScooterPage enterMetroInput(String text) {
        webDriver.findElement(metroInput).sendKeys(text);
        return this;
    }

    //клик по выбранной станции метро
    public OrderScooterPage clickMetroClick() {
        webDriver.findElement(metroClick).click();
        return this;
    }

    //ввод номера телефона
    public OrderScooterPage enterTelephoneInput(String text) {
        webDriver.findElement(telephoneInput).sendKeys(text);
        return this;
    }

    //закрытие кук
    public OrderScooterPage clickCookieButton() {
        webDriver.findElement(cookieButton).click();
        return this;
    }

    //клик по кнопке "далее"
    public OrderScooterPage clickNextButton() {
        webDriver.findElement(nextButton).click();
        return this;
    }

    //методы для второй страницы заказа

    //ввод даты
    public OrderScooterPage enterDataInput(String text) {
        webDriver.findElement(dataInput).sendKeys(text);
        return this;
    }

    //закрытие календаря
    public OrderScooterPage clickCloseCalendar() {
        webDriver.findElement(closeCalendar).click();
        return this;
    }

    //клик для выпадающего списка
    public OrderScooterPage clickTimeInput() {
        webDriver.findElement(timeInput).click();
        return this;
    }

    //выбор количества суток
    public OrderScooterPage clickChooseTimeInput() {
        webDriver.findElement(chooseTimeInput).click();
        return this;
    }

    //выбор чекбокса черного цвета
    public OrderScooterPage clickBlackCheckboxInput() {
        webDriver.findElement(blackCheckboxInput).click();
        return this;
    }

    //выбор чекбокса серого цвета
    public OrderScooterPage clickGreyCheckboxInput() {
        webDriver.findElement(greyCheckboxInput).click();
        return this;
    }

    //кнопка закать на второй странице заказа
    public OrderScooterPage clickOrderButtonFinish() {
        webDriver.findElement(orderButtonFinish).click();
        return this;
    }

    //кнопка "да" в модалке подтверждения заказа
    public OrderScooterPage clickOrderButtonConfirm() {
        webDriver.findElement(orderButtonConfirm).click();
        return this;
    }
// проверка наличия текста "заказ оформлен"
    public OrderScooterPage textOrderConfirmation() {
        String actualText = webDriver.findElement(orderConfirmation).getText();
        Assertions.assertEquals("НЕт. Всем самокатов! И Москве, и Московской области.", actualText, "Текст кнопки не совпадает с ожидаемым");
        return this;
    }
}
