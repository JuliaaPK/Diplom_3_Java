package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends CommonPage {

    private final By nameField = By.xpath(".//label[contains(text(), 'Имя')]/following-sibling::input");

    private final By signUpButton = By.xpath(".//button[text() = 'Зарегистрироваться']");

    private final By wrongPasswordText = By.xpath(".//p[text() = 'Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввод данных в поле Имя")
    public void fillNameField(String name) {
        getVisibleElement(nameField).sendKeys(name);
    }

    @Step("Нажатие на кнопку Зарегистрироваться")
    public void clickSignUpButton() {
        getClickableElement(signUpButton).click();
    }

    @Step("Заполнение формы")
    public void fillFullForm(String name, String email, String password) {
        fillNameField(name);
        fillEmailField(email);
        fillPasswordField(password);
    }

    @Step("Получение текста Некорректный пароль")
    public String getTextOfWrongPassword() {
        return getVisibleElement(wrongPasswordText).getText();
    }
}