package pom;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class QuestionPage {
    private final String url = "https://qa-scooter.praktikum-services.ru/";
    private final WebDriver webDriver;
    // Локаторы для "Вопросы о важном"

    //Скролл до Важных вопросов
    // Локаторы вопросы
    public final By question = By.xpath("//div[contains(@class,'Home_SubHeader__zwi_E') and text()='Вопросы о важном']");
    //Первый вопрос в "Вопросы о важном"
    public final By question1 = By.xpath("//div[@id='accordion__heading-0']");
    //Второй вопрос в "Вопросы о важном"
    public final By question2 = By.xpath("//div[@id='accordion__heading-1']");
    //Третий вопрос в "Вопросы о важном"
    public final By question3 = By.xpath("//div[@id='accordion__heading-2']");
    //Четвертый вопрос в "Вопросы о важном"
    public final By question4 = By.xpath("//div[@id='accordion__heading-3']");
    //Пятый вопрос в "Вопросы о важном"
    public final By question5 = By.xpath("//div[@id='accordion__heading-4']");
    //Шестой вопрос в "Вопросы о важном"
    public final By question6 = By.xpath("//div[@id='accordion__heading-5']");
    //Седьмой вопрос в "Вопросы о важном"
    public final By question7 = By.xpath("//div[@id='accordion__heading-6']");
    //Восьмой вопрос в "Вопросы о важном"
    public final By question8 = By.xpath("//div[@id='accordion__heading-7']");
    //Закрыть куки
    private final By cookieButton = By.xpath("//button[@class='App_CookieButton__3cvqF']");


    //Локаторы ответы
    //Первый ответ в блоке "Вопросы о важном"
    public final By answer1 = By.xpath("//div[@id='accordion__panel-0']");
    //Второй ответ в блоке "Вопросы о важном"
    public final By answer2 = By.xpath("//div[@id='accordion__panel-1']");
    //Третий ответ в блоке "Вопросы о важном"
    public final By answer3 = By.xpath("//div[@id='accordion__panel-2']");
    //Четвертый ответ в блоке "Вопросы о важном"
    public final By answer4 = By.xpath("//div[@id='accordion__panel-3']");
    //Пятый ответ в блоке "Вопросы о важном"
    public final By answer5 = By.xpath("//div[@id='accordion__panel-4']");
    //Шестой ответ в блоке "Вопросы о важном"
    public final By answer6 = By.xpath("//div[@id='accordion__panel-5']");
    //Седьмой ответ в блоке "Вопросы о важном"
    public final By answer7 = By.xpath("//div[@id='accordion__panel-6']");
    //Восьмой ответ в блоке "Вопросы о важном"
    public final By answer8 = By.xpath("//div[@id='accordion__panel-7']");

    public QuestionPage(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public QuestionPage open() {
        webDriver.get(url);
        return this;
    }
    // Методы для проверки блока "Вопросы о важном". Раскрытие вопросов
    public QuestionPage scrollQuestion() {
        WebElement buttonElement = webDriver.findElement(question);
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", buttonElement);
        return this;
    }

    public QuestionPage clickQuestion1() {
        webDriver.findElement(question1).click();
        return this;
    }

    public QuestionPage clickQuestion2() {
        webDriver.findElement(question2).click();
        return this;
    }

    public QuestionPage clickQuestion3() {
        webDriver.findElement(question3).click();
        return this;
    }

    public QuestionPage clickQuestion4() {
        webDriver.findElement(question4).click();
        return this;
    }

    public QuestionPage clickQuestion5() {
        webDriver.findElement(question5).click();
        return this;
    }

    public QuestionPage clickQuestion6() {
        webDriver.findElement(question6).click();
        return this;
    }

    public QuestionPage clickQuestion7() {
        webDriver.findElement(question7).click();
        return this;
    }

    public QuestionPage clickQuestion8() {
        webDriver.findElement(question8).click();
        return this;
    }


    // Методы для проверки блока "Вопросы о важном". Правильность вопросов
    public QuestionPage textQuestion1() {
        String actualText = webDriver.findElement(question1).getText();
        Assertions.assertEquals("Сколько это стоит? И как оплатить?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }

    public QuestionPage textQuestion2() {
        String actualText = webDriver.findElement(question2).getText();
        Assertions.assertEquals("Хочу сразу несколько самокатов! Так можно?", actualText, "Текст  не совпадает с ожидаемым");
        return this;
    }

    public QuestionPage textQuestion3() {
        String actualText = webDriver.findElement(question3).getText();
        Assertions.assertEquals("Как рассчитывается время аренды?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textQuestion4() {
        String actualText = webDriver.findElement(question4).getText();
        Assertions.assertEquals("Можно ли заказать самокат прямо на сегодня?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textQuestion5() {
        String actualText = webDriver.findElement(question5).getText();
        Assertions.assertEquals("Можно ли продлить заказ или вернуть самокат раньше?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textQuestion6() {
        String actualText = webDriver.findElement(question6).getText();
        Assertions.assertEquals("Вы привозите зарядку вместе с самокатом?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textQuestion7() {
        String actualText = webDriver.findElement(question7).getText();
        Assertions.assertEquals("Можно ли отменить заказ?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textQuestion8() {
        String actualText = webDriver.findElement(question8).getText();
        Assertions.assertEquals("Я живу за МКАДом, привезёте?", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    // Методы для проверки блока "Вопросы о важном". Ответы на вопросы

    public QuestionPage textAnswer1() {
        String actualText = webDriver.findElement(answer1).getText();
        Assertions.assertEquals("Сутки — 400 рублей. Оплата курьеру — наличными или картой.", actualText, "Текст кнопки не совпадает с ожидаемым");
        return this;
    }

    public QuestionPage textAnswer2() {
        String actualText = webDriver.findElement(answer2).getText();
        Assertions.assertEquals("Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.", actualText, "Текст кнопки не совпадает с ожидаемым");
        return this;
    }

    public QuestionPage textAnswer3() {
        String actualText = webDriver.findElement(answer3).getText();
        Assertions.assertEquals("Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textAnswer4() {
        String actualText = webDriver.findElement(answer4).getText();
        Assertions.assertEquals("Только начиная с завтрашнего дня. Но скоро станем расторопнее.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textAnswer5() {
        String actualText = webDriver.findElement(answer5).getText();
        Assertions.assertEquals("Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textAnswer6() {
        String actualText = webDriver.findElement(answer6).getText();
        Assertions.assertEquals("Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без передышек и во сне. Зарядка не понадобится.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textAnswer7() {
        String actualText = webDriver.findElement(answer7).getText();
        Assertions.assertEquals("Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    public QuestionPage textAnswer8() {
        String actualText = webDriver.findElement(answer8).getText();
        Assertions.assertEquals("Да. Всем самокатов! И Москве, и Московской области.", actualText, "Текст не совпадает с ожидаемым");
        return this;
    }
    //закрытие кук
    public QuestionPage clickCookieButton() {
        webDriver.findElement(cookieButton).click();
        return this;
    }

}
