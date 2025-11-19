package edu.praktikum.sprint6;

import edu.praktikum.sprint6.pom.MainPage;
import edu.praktikum.sprint6.pom.MainPageForSteps;
import edu.praktikum.sprint6.steps.Steps;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static edu.praktikum.sprint6.utils.Utils.randomString;
import static java.time.Duration.ofSeconds;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderStatusTest {

    private WebDriver webDriver;

    @BeforeEach
    public void setUp() {
        webDriver = new ChromeDriver();
        webDriver.manage().timeouts().implicitlyWait(ofSeconds(3));
    }

    @Test
    public void notExistingOrderMessage() {
        MainPage mainPage = new MainPage(webDriver);

        mainPage.open()
                .clickOrderStatusButton()
                .enterOrderInput(randomString())
                .clickGoButton();

        assertTrue(mainPage.notFoundIsShown());
    }

    @Test
    public void notExistingOrderMessageSteps() {
        MainPageForSteps mainPage = new MainPageForSteps();
        Steps steps = new Steps(webDriver);

        steps.open(mainPage.getUrl())
                .click(mainPage.getOrderStatusButton())
                .enter(mainPage.getOrderInput(), randomString())
                .click(mainPage.getGoButton());

        assertTrue(steps.isShown(mainPage.getNotFoundMessage()));
    }

    @AfterEach
    public void tearDown() {
        webDriver.quit();
    }
}
