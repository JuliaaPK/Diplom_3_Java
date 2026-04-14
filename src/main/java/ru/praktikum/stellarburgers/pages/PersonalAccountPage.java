package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PersonalAccountPage extends CommonPage {

    private final By profile = By.xpath(".//a[text() = 'Профиль']");

    private final By outButton = By.xpath(".//button[text() = 'Выход']");

    public PersonalAccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажатие на кнопку Выход")
    public void clickOutButton() {
        getClickableElement(outButton).click();
    }

    @Step("Получение текста кнопки Профиль")
    public String getTextButtonProfile() {
        return getVisibleElement(profile).getText();
    }

    @Step("Ожидание появления кнопки Профиль")
    public void waitUntilProfileVisible() {
        getVisibleElement(profile);
    }
}