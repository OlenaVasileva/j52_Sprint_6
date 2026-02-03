import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pom.QuestionPage;

import java.time.Duration;

public class QuestionTest {

    private WebDriver webDriver;

    @BeforeEach
    public void SetUP() {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void getQuestionPage() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion1()
                .textQuestion1()
                .textAnswer1()
                .clickQuestion2()
                .textQuestion2()
                .textAnswer2()
                .clickQuestion3()
                .textQuestion3()
                .textAnswer3()
                .clickQuestion4()
                .textQuestion4()
                .textAnswer4()
                .clickQuestion5()
                .textQuestion5()
                .textAnswer5()
                .clickQuestion6()
                .textQuestion6()
                .textAnswer6()
                .clickCookieButton()
                .clickQuestion7()
                .textQuestion7()
                .textAnswer7()
                .clickQuestion8()
                .textQuestion8()
                .textAnswer8();

    }


    //Еще есть вариант разделить тесты. Для каждого вопроса-ответа свой тест
    @Test
    public void getQuestionPageQuestion1() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion1()
                .textQuestion1()
                .textAnswer1();
    }

    @Test
    public void getQuestionPageQuestion2() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion2()
                .textQuestion2()
                .textAnswer2();
    }

    @Test
    public void getQuestionPageQuestion3() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion3()
                .textQuestion3()
                .textAnswer3();
    }

    @Test
    public void getQuestionPageQuestion4() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion4()
                .textQuestion4()
                .textAnswer4();
    }

    @Test
    public void getQuestionPageQuestion5() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion5()
                .textQuestion5()
                .textAnswer5();
    }

    @Test
    public void getQuestionPageQuestion6() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion6()
                .textQuestion6()
                .textAnswer6();
    }

    @Test
    public void getQuestionPageQuestion7() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion7()
                .textQuestion7()
                .textAnswer7();
    }

    @Test
    public void getQuestionPageQuestion8() {
        QuestionPage questionPage = new QuestionPage(webDriver);
        questionPage.open()
                .scrollQuestion()
                .clickQuestion8()
                .textQuestion8()
                .textAnswer8();
    }


    @AfterEach
    public void tearDown() {
        webDriver.quit();
    }
}
