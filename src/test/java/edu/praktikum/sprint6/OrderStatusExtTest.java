package edu.praktikum.sprint6;

import edu.praktikum.sprint6.extensions.BrowserExtension;
import edu.praktikum.sprint6.pom.MainPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import static edu.praktikum.sprint6.utils.Utils.randomString;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderStatusExtTest {

    @RegisterExtension
    public BrowserExtension browserExtension = new BrowserExtension();

    @Test
    public void notExistingOrderMessage() {
        MainPage mainPage = new MainPage(browserExtension.getWebDriver());

        mainPage.open()
                .clickOrderStatusButton()
                .enterOrderInput(randomString())
                .clickGoButton();

        assertTrue(mainPage.notFoundIsShown());
    }
}
