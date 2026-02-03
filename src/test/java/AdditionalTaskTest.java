import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pom.AdditionalTaskPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AdditionalTaskTest {
    private WebDriver webDriver;
    private static final String scooterHomePage = "https://qa-scooter.praktikum-services.ru/";
    private static final String yandexMainPage = "ya.ru";

    @BeforeEach
    public void SetUP() {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void testLogoYandex() {
        AdditionalTaskPage additionalTaskPage = new AdditionalTaskPage(webDriver);
        additionalTaskPage.open()
                .clickLogoYandex();
        assertTrue(webDriver.getCurrentUrl().contains(yandexMainPage),
                "Страница Яндекса не открылась");
    }

    @Test
    public void testLogoScooter() {
        AdditionalTaskPage additionalTaskPage = new AdditionalTaskPage(webDriver);
        additionalTaskPage.open()
                .clickOrderButton()
                .clickLogoScooter();
        assertTrue(webDriver.getCurrentUrl().contains(scooterHomePage), "Главная страница не открылась");
    }

    @Test
    public void testValidateErrors() {
        AdditionalTaskPage additionalTaskPage = new AdditionalTaskPage(webDriver);
        additionalTaskPage.open()
                .clickOrderButton()
                .enterNameInput("1111")
                .enterSurnameInput("2222")
                .enterAddresInput("//?,")
                .enterMetroInput("hjkhj")
                .enterTelephoneInput("fggnjbk")
                .clickCookieButton()
                .clickNextButton()
                .textIncorrectName()
                .textIncorrectSurname()
                .textIncorrectMetro()
                .textIncorrectAddres()
                .textIncorrectNumberPhone();
    }

    @AfterEach
    public void tearDown() {
        webDriver.quit();
    }


}
