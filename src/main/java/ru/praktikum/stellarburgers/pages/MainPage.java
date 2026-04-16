package ru.praktikum.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class MainPage extends CommonPage {

    private final By personalAccountButton = By.xpath(".//p[text() = 'Личный Кабинет']/..");

    private final By signInAccountButton = By.xpath(".//button[text() = 'Войти в аккаунт']");

    private final By constructorButton = By.xpath(".//p[text() = 'Конструктор']/..");

    private final By stellarBurgersLogo = By.xpath(".//div[@class = 'AppHeader_header__logo__2D0X2']/a");

    private final By makeOrder = By.xpath(".//button[text() = 'Оформить заказ']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем сайт StellarBurgers")
    public void init() {
        toUrlWithRetriesAndWait(Urls.BASE_URL, stellarBurgersLogo,5, 3);
    }

    @Step("Определяем видимость кнопки Личный кабинет")
    public void waitUntilButtonVisible() {
        getVisibleElement(personalAccountButton);
    }

    @Step("Определяем видимость кнопки Оформить заказ")
    public void waitUntilMakeOrderButtonVisible() {
        getVisibleElement(makeOrder);
    }

    @Step("Нажатие на кнопку Личный кабинет")
    public void clickPersonalAccountButton() {
        getClickableElement(personalAccountButton).click();
    }

    @Step("Нажатие на кнопку Войти в аккаунт")
    public void clickSignInAccountButton() {
        getClickableElement(signInAccountButton).click();
    }

    @Step("Получаем текст кнопки Оформить заказ")
    public String textOfButtonOrder() {
        return getVisibleElement(makeOrder).getText();
    }

    @Step("Нажатие на логотип StellarBurgers")
    public void clickStellarBurgerLogo() {
        getClickableElement(stellarBurgersLogo).click();
    }

    @Step("Нажатие на кнопку Конструктор")
    public void clickConstructorButton() {
        getClickableElement(constructorButton).click();
    }
}