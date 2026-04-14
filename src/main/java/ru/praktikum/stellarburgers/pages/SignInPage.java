package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends CommonPage {

    private final By signInButton = By.xpath(".//button[text() = 'Войти']");

    private final By signUpLink = By.xpath(".//a[text() = 'Зарегистрироваться']");

    private final By recoverPasswordButton = By.xpath(".//a[text() = 'Восстановить пароль']");


    public SignInPage(WebDriver driver) {
        super(driver);
    }

    @Step("Нажатие на кнопку Войти на странице авторизации")
    public void clickSignInButton() {
        getClickableElement(signInButton).click();
    }

    @Step("Нажатие на ссылку Зарегистрироваться")
    public void clickSignUpLink() {
        getClickableElement(signUpLink).click();
    }

    @Step("Нажатие на ссылку Восстановить пароль")
    public void clickRecoverPasswordButton() {
        getClickableElement(recoverPasswordButton).click();
    }

    @Step("Ожидание появления кнопки Войти")
    public void waitUntilButtonVisible() {
        getVisibleElement(signInButton);
    }

    @Step("Заполнение формы авторизации")
    public void fillFullForm(String email, String password) {
        fillEmailField(email);
        fillPasswordField(password);
    }

    @Step("Получение текста кнопки Войти")
    public String getSignInButtonText() {
        return getVisibleElement(signInButton).getText();
    }
}