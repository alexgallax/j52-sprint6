package edu.praktikum.sprint6.pom;

import org.openqa.selenium.By;

public class MainPageForSteps {

    private final String url = "https://qa-scooter.praktikum-services.ru/";

    private final By orderStatusButton = By.xpath("//button[@class='Header_Link__1TAG7']");
    private final By orderInput = By.xpath("//input[contains(@class, 'Header_Input__xIoUq')]");
    private final By goButton = By.xpath("//button[text()='Go!']");

    private final By notFoundMessage = By.xpath("//img[@alt='Not found']");

    public String getUrl() {
        return url;
    }

    public By getOrderStatusButton() {
        return orderStatusButton;
    }

    public By getOrderInput() {
        return orderInput;
    }

    public By getGoButton() {
        return goButton;
    }

    public By getNotFoundMessage() {
        return notFoundMessage;
    }
}
