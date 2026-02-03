package pom;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class AdditionalTaskPage {

    private final String url = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver webDriver;

    // Локаторы для дополнительного задания

    //логотип «Самоката»
    public final By logoScooter = By.xpath("//img[@alt='Scooter']");
    //Кнопка заказать верхняя
    private final By orderButton = By.xpath("//button[@class='Button_Button__ra12g']");


    // логотип Яндекса
    public final By logoYandex = By.xpath("//a[@class='Header_LogoYandex__3TSOI']");


    //Локаторы для ввода данных в поля
    //Имя
    private final By nameInput = By.xpath("//input[@placeholder='* Имя']");
    //Фамилия
    private final By surnameInput = By.xpath("//input[@placeholder='* Фамилия']");
    //Адрес
    private final By addresInput = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    //Ввод станции метро
    private final By metroInput = By.xpath("//input[@class= 'select-search__input']");
    // Ввод номера телефона
    private final By telephoneInput = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");


    //Локаторы для проверки ошибок для полей формы заказа первая страница
    //введите корректное имя
    public final By incorrectName = By.xpath("//div[contains(@class,'Input_Visible___syz6') and text()='Введите корректное имя']");
    //введите корректную фамилию
    public final By incorrectSurname = By.xpath("//div[contains(@class,'Input_Visible___syz6') and text()='Введите корректную фамилию']");
    //введите станцию метро
    private final By incorrectMetro = By.xpath("//div[@class='Order_MetroError__1BtZb']");
    //введите корректный адрес
    public final By incorrectAddres = By.xpath("//div[contains(@class,'Input_Visible___syz6') and text()='Введите корректный адрес']");
    //введите корректный номер телефона
    public final By incorrectNumberPhone = By.xpath("//div[contains(@class,'Input_Visible___syz6') and text()=Введите корректный номер']");
    //Закрыть куки
    private final By cookieButton = By.xpath("//button[@class='App_CookieButton__3cvqF']");
    //Кнопка далее
    private final By nextButton = By.xpath("//button[contains(@class, 'Button_Middle__1CSJM')]");


    public AdditionalTaskPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public AdditionalTaskPage open() {
        webDriver.get(url);
        return this;
    }
//Метод для проверки лого Самоката
public AdditionalTaskPage clickLogoScooter() {
    webDriver.findElement(logoScooter).click();
    return this;
}

    //Метод для проверки лого Яндекса клик по логотипу Яндекс
    public AdditionalTaskPage clickLogoYandex() {
        webDriver.findElement(logoYandex).click();
        return this;
    }


    //методы для проверки ошибок первой страницы заказа
    //Клик по кнопке заказать верхней
    public AdditionalTaskPage clickOrderButton() {
        webDriver.findElement(orderButton).click();
        return this;
    }

    //ввод имени
    public AdditionalTaskPage enterNameInput(String text) {
        webDriver.findElement(nameInput).sendKeys(text);
        return this;
    }

    //ввод фамилии
    public AdditionalTaskPage enterSurnameInput(String text) {
        webDriver.findElement(surnameInput).sendKeys(text);
        return this;
    }

    //ввод адреса
    public AdditionalTaskPage enterAddresInput(String text) {
        webDriver.findElement(addresInput).sendKeys(text);
        return this;
    }

    //ввод станции метро
    public AdditionalTaskPage enterMetroInput(String text) {
        webDriver.findElement(metroInput).sendKeys(text);
        return this;
    }
    //ввод номера телефона

    public AdditionalTaskPage enterTelephoneInput(String text) {
        webDriver.findElement(telephoneInput).sendKeys(text);
        return this;
    }

    //закрытие кук
    public AdditionalTaskPage clickCookieButton() {
        webDriver.findElement(cookieButton).click();
        return this;
    }

    //клик по кнопке "далее"
    public AdditionalTaskPage clickNextButton() {
        webDriver.findElement(nextButton).click();
        return this;
    }

    // Проверка текста
    public AdditionalTaskPage textIncorrectName() {
        String actualText = webDriver.findElement(incorrectName).getText();
        Assertions.assertEquals("Введите корректное имя", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

    public AdditionalTaskPage textIncorrectSurname() {
        String actualText = webDriver.findElement(incorrectSurname).getText();
        Assertions.assertEquals("Введите корректную фамилию", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

    public AdditionalTaskPage textIncorrectMetro() {
        String actualText = webDriver.findElement(incorrectMetro).getText();
        Assertions.assertEquals("Выберите станцию", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

    public AdditionalTaskPage textIncorrectAddres() {
        String actualText = webDriver.findElement(incorrectAddres).getText();
        Assertions.assertEquals("Введите корректный адрес", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

    public AdditionalTaskPage textIncorrectNumberPhone() {
        String actualText = webDriver.findElement(incorrectNumberPhone).getText();
        Assertions.assertEquals("Введите корректный номер", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

}

