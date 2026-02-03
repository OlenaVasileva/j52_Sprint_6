
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pom.OrderScooterPage;
import java.time.Duration;
import java.util.stream.Stream;



public class OrderScooterTest {

    private WebDriver webDriver;

    @BeforeEach
    public void SetUP() {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @ParameterizedTest
    @MethodSource("argumentsForOrderForm")
    void testOrderForm(String name, String surname, String address, String metroStation, String phoneNumber,
                       String deliveryDate) {

        OrderScooterPage orderPage = new OrderScooterPage(webDriver);
        orderPage.open()
                .clickOrderButton()
                .enterNameInput(name)
                .enterSurnameInput(surname)
                .enterAddressInput(address)
                .enterMetroInput(metroStation)
                .clickMetroClick()
                .enterTelephoneInput(phoneNumber)
                .clickCookieButton()
                .clickNextButton()
                .enterDataInput(deliveryDate)
                .clickCloseCalendar()
                .clickTimeInput()
                .clickChooseTimeInput()
                .clickBlackCheckboxInput()
                .clickOrderButtonFinish()
                .clickOrderButtonConfirm()
                .textOrderConfirmation();



    }

    private static Stream<Arguments> argumentsForOrderForm() {
        return Stream.of(
                Arguments.of("Алена", "Васильева", "ул. Зеленая, д. 12", "ВДНХ", "79562363636", "02.02.2026"),
                Arguments.of("Сергей", "Козлов", "Севастопольский проспект, д. 34", "Баррикадная", "79857895232", "03.02.2026")
        );
    }


    @ParameterizedTest
    @MethodSource("argumentsForOrderForm2")
    void testOrderForm2(String name, String surname, String address, String metroStation, String phoneNumber,
                        String deliveryDate) {

        OrderScooterPage mainPage = new OrderScooterPage(webDriver);

        mainPage.open()
                .scrollQuestion()
                .clickOrderButtonBottom()
                .enterNameInput(name)
                .enterSurnameInput(surname)
                .enterAddressInput(address)
                .enterMetroInput(metroStation)
                .clickMetroClick()
                .enterTelephoneInput(phoneNumber)
                .clickCookieButton()
                .clickNextButton()
                .enterDataInput(deliveryDate)
                .clickCloseCalendar()
                .clickTimeInput()
                .clickChooseTimeInput()
                .clickGreyCheckboxInput()
                .clickOrderButtonFinish()
                .clickOrderButtonConfirm()
                .textOrderConfirmation();

    }

    private static Stream<Arguments> argumentsForOrderForm2() {
        return Stream.of(
                Arguments.of("Алена", "Васильева", "ул. Зеленая, д. 12", "ВДНХ", "79562363636", "02.02.2026"),
                Arguments.of("Сергей", "Козлов", "Севастопольский проспект, д. 34", "Баррикадная", "79857895232", "03.02.2026")
        );
    }


    @AfterEach
    public void tearDown() {
        webDriver.quit();
    }

}


